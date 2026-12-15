import java.util.*;

public class AntiTagSw {

    static class Config {
        final String name = "antitagsw";
        final List<String> alias = Arrays.asList("antitag", "antistatustag");
        final String category = "group";
        final String description = "Mengaktifkan/menonaktifkan anti tag status di grup";
        final String usage = ".antitagsw <on/off>";
        final String example = ".antitagsw on";
        final boolean isOwner = false, isPremium = false, isGroup = true, isPrivate = false;
        final int cooldown = 3, energi = 0;
        final boolean isEnabled = true, isAdmin = true, isBotAdmin = true;
    }

    static final Config CONFIG = new Config();

    static class Db {
        private final Map<String, Map<String, String>> groups = new HashMap<String, Map<String, String>>();

        Map<String, String> getGroup(String id) {
            Map<String, String> g = groups.get(id);
            return g == null ? new HashMap<String, String>() : g;
        }

        void setGroup(String id, Map<String, String> data) {
            groups.put(id, data);
        }
    }

    static class Msg {
        final String chat, prefix;
        final List<String> args;

        Msg(String chat, String prefix, List<String> args) {
            this.chat = chat;
            this.prefix = prefix;
            this.args = args;
        }

        void reply(String text) {
            System.out.println(text + "\n");
        }
    }

    static void handler(Msg m, Db db) {
        String action = m.args.isEmpty() ? null : m.args.get(0).toLowerCase();
        String groupId = m.chat;
        Map<String, String> group = new HashMap<String, String>(db.getGroup(groupId));

        if (action == null) {
            String status = group.containsKey("antitagsw") ? group.get("antitagsw") : "off";
            m.reply(
                "📢 *ᴀɴᴛɪᴛᴀɢsᴡ sᴇᴛᴛɪɴɢs*\n\n" +
                "> Status: *" + (status.equals("on") ? "✅ Aktif" : "❌ Nonaktif") + "*\n\n" +
                "> Fitur ini menghapus pesan tag status\n" +
                "> (groupStatusMentionMessage)\n\n" +
                "```━━━ ᴘɪʟɪʜᴀɴ ━━━```\n" +
                "> `" + m.prefix + "antitagsw on` → Aktifkan\n" +
                "> `" + m.prefix + "antitagsw off` → Nonaktifkan");
            return;
        }

        if (action.equals("on")) {
            group.put("antitagsw", "on");
            db.setGroup(groupId, group);
            m.reply(
                "✅ *ᴀɴᴛɪᴛᴀɢsᴡ ᴀᴋᴛɪꜰ*\n\n" +
                "> Anti tag status berhasil diaktifkan!\n" +
                "> Pesan tag status akan dihapus otomatis.");
            return;
        }

        if (action.equals("off")) {
            group.put("antitagsw", "off");
            db.setGroup(groupId, group);
            m.reply(
                "❌ *ᴀɴᴛɪᴛᴀɢsᴡ ɴᴏɴᴀᴋᴛɪꜰ*\n\n" +
                "> Anti tag status berhasil dinonaktifkan.");
            return;
        }

        m.reply(
            "❌ *ᴘɪʟɪʜᴀɴ ᴛɪᴅᴀᴋ ᴠᴀʟɪᴅ*\n\n" +
            "> Gunakan: on atau off");
    }

    public static void main(String[] a) {
        Db db = new Db();
        String prefix = ".";
        String chat = "120363000000000000@g.us";
        Scanner sc = new Scanner(System.in);
        System.out.println("Ketik: .antitagsw on/off (exit untuk keluar)\n");

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            if (!line.startsWith(prefix)) continue;

            String[] p = line.substring(prefix.length()).split("\\s+");
            String cmd = p[0].toLowerCase();
            if (!CONFIG.isEnabled) continue;
            if (!cmd.equals(CONFIG.name) && !CONFIG.alias.contains(cmd)) continue;

            handler(new Msg(chat, prefix, Arrays.asList(p).subList(1, p.length)), db);
        }
    }
}
