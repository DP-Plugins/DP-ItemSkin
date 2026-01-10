<center><img src="https://i.postimg.cc/MKPVVR1s/dplogo-512.png" alt="logo"></center>
<center><img src="https://i.postimg.cc/RZ9dqPFx/introduce.png" alt="introduce"></center>

This plugin provides a GUI-based system for creating and applying item skins on a Minecraft server.  
Server admins can define skin categories filled with custom-model-data items, and players can apply skins by dragging them onto items.  
All skin data is saved automatically and managed fully in-game.

---

<center><img src="https://i.postimg.cc/RZ9dqP08/description.png" alt="description"></center>

- Create **skin categories** that contain custom-model-data skin items  
- Apply skins using **drag-and-drop** directly in the GUI  
- Supports a configurable **remove-skin item** to restore original item appearance  
- Easily manage categories with in-game admin commands  
- Automatic saving of all skin data and categories  

---

<center><img src="https://i.postimg.cc/rwcjzhpH/depend-plugin.png" alt="depend-plugin"></center>

- All DP-Plugins require the **`DPP-Core`** plugin  
- The plugin will not work if **`DPP-Core`** is not installed  
- You can download **`DPP-Core`** here: <a href="https://github.com/DP-Plugins/DPP-Core/releases" target="_blank">Click me!</a>  
- No economy or PlaceholderAPI dependency required  

---

<center><img src="https://i.postimg.cc/dV01RxJB/installation.png" alt="installation"></center>

1️⃣ Place the **`DPP-Core`** plugin and this plugin file (**`DP-ItemSkin-*.jar`**) into your server’s **`plugins`** folder  

2️⃣ Restart the server, and the plugin will be automatically enabled  

3️⃣ Configure the remove-skin item and categories using in-game commands  

---

<center><img src="https://i.postimg.cc/jSKcC85K/settings.png" alt="settings"></center>

- **`config.yml`**  
  - Plugin message prefix  
  - Remove-skin item configuration  

---

<center><img src="https://i.postimg.cc/SxqdjZKw/command.png" alt="command"></center>

❗ Some commands require admin permission (`dpis.admin`)

**Command List and Examples**

| Command | Permission | Description | Example |
|---|---|---|---|
| `/dpis create <name>` | dpis.admin | Create skin category | `/dpis create MagicSwords` |
| `/dpis edit <name>` | dpis.admin | Edit category skins | `/dpis edit MagicSwords` |
| `/dpis delete <name>` | dpis.admin | Delete category | `/dpis delete MagicSwords` |
| `/dpis maxpage <name> <page>` | dpis.admin | Set max pages | `/dpis maxpage MagicSwords 3` |
| `/dpis open <name>` | dpis.use | Open skin GUI | `/dpis open MagicSwords` |
| `/dpis rsset` | dpis.admin | Set remove-skin item | `/dpis rsset` |
| `/dpis rsget` | dpis.admin | Get remove-skin item | `/dpis rsget` |
| `/dpis reload` | dpis.admin | Reload plugin data | `/dpis reload` |

**❗Notes when using commands**

- Category names must not contain spaces  
- Skin items use CustomModelData internally  
- Remove-skin item restores original item appearance  
- Admin commands require **OP** or `dpis.admin` permission  

---

<center><img src="https://i.postimg.cc/Z5ZH0fqL/api-integration.png" alt="api-integration"></center>

- No API integration is used

---

<center><a href="https://discord.gg/JnMCqkn2FX"><img src="https://i.postimg.cc/4xZPn8dC/discord.png" alt="discord"></a></center>

- https://discord.gg/JnMCqkn2FX  
- Join our Discord for support, bug reports, or feature requests  
- Feedback and improvement ideas are always welcome!

---
