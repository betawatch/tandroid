// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x45 {
    public static final x45 E;
    public static final x45 F;
    public static final x45 G;
    public static final x45 H;
    public static final x45 I;
    public static final x45 J;
    public static final x45 K;
    public static final x45 L;
    public static final x45 M;
    public static final x45 N;
    public static final x45 O;
    public static final x45 P;
    public static final x45 Q;
    public static final x45 R;
    public static final x45 S;
    public static final x45 T;
    public static final /* synthetic */ x45[] U;
    public static final x45 f;
    public static final x45 h;
    public static final x45 n;
    public static final x45 r;
    public static final x45 s;
    public static final x45 w;
    public static final x45 x;
    public static final x45 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* JADX INFO: Fake field, exist only in values array */
    x45 EF9;

    /* JADX INFO: Fake field, exist only in values array */
    x45 EF1;

    static {
        x45 x45Var = new x45("CONTACTS", 0, R.raw.tab_contacts);
        f = x45Var;
        x45 x45Var2 = new x45("NEWS", 1, R.raw.tab_news);
        h = x45Var2;
        x45 x45Var3 = new x45("CALLS", 2, R.raw.tab_calls);
        n = x45Var3;
        x45 x45Var4 = new x45("CHATS", 3, R.raw.tab_chats);
        r = x45Var4;
        x45 x45Var5 = new x45("SETTINGS", 4, R.raw.tab_settings);
        s = x45Var5;
        x45 x45Var6 = new x45(5, R.raw.tab_checklist, R.raw.tab_checklist_reverse, "CHECKLIST");
        w = x45Var6;
        x45 x45Var7 = new x45(6, R.raw.tab_colors, R.raw.tab_colors_reverse, "COLORS");
        x = x45Var7;
        x45 x45Var8 = new x45(7, R.raw.tab_files, R.raw.tab_files_reverse, "FILES");
        y = x45Var8;
        x45 x45Var9 = new x45(8, R.raw.tab_gallery, R.raw.tab_gallery_reverse, "GALLERY");
        E = x45Var9;
        x45 x45Var10 = new x45(9, R.raw.tab_gift, R.raw.tab_gift_reverse, "GIFT");
        x45 x45Var11 = new x45(10, R.raw.tab_location, R.raw.tab_location_reverse, "LOCATION");
        F = x45Var11;
        x45 x45Var12 = new x45(11, R.raw.tab_sticker, R.raw.tab_sticker_reverse, "STICKER");
        G = x45Var12;
        x45 x45Var13 = new x45(12, R.raw.tab_emoji, R.raw.tab_emoji_reverse, "EMOJI");
        H = x45Var13;
        x45 x45Var14 = new x45(13, R.raw.tab_models, R.raw.tab_models_reverse, "MODELS");
        I = x45Var14;
        x45 x45Var15 = new x45(14, R.raw.tab_music, R.raw.tab_music_reverse, "MUSIC");
        J = x45Var15;
        x45 x45Var16 = new x45(15, R.raw.tab_poll, R.raw.tab_poll_reverse, "POLL");
        K = x45Var16;
        x45 x45Var17 = new x45(16, R.raw.tab_symbols, R.raw.tab_symbols_reverse, "SYMBOLS");
        L = x45Var17;
        x45 x45Var18 = new x45(17, R.raw.tab_reply, R.raw.tab_reply_reverse, "REPLIES");
        M = x45Var18;
        x45 x45Var19 = new x45(18, R.raw.tab_wallet, R.raw.tab_wallet_reverse, "WALLET");
        x45 x45Var20 = new x45();
        N = x45Var20;
        x45 x45Var21 = new x45(20, R.raw.tab_article, R.raw.tab_article_reverse, "ARTICLE");
        O = x45Var21;
        x45 x45Var22 = new x45(21, R.raw.gram, R.raw.gram_reverse, "GRAM");
        P = x45Var22;
        x45 x45Var23 = new x45(22, R.raw.boosts, 25, 49, "BOOSTS");
        Q = x45Var23;
        x45 x45Var24 = new x45(23, R.raw.monetize, 19, 45, "MONETIZATION");
        R = x45Var24;
        x45 x45Var25 = new x45(24, R.raw.msg_stories_saved, 20, 40, "STORIES_SAVED");
        S = x45Var25;
        x45 x45Var26 = new x45("STORIES_ARCHIVE", 25, R.raw.msg_stories_archive);
        T = x45Var26;
        U = new x45[]{x45Var, x45Var2, x45Var3, x45Var4, x45Var5, x45Var6, x45Var7, x45Var8, x45Var9, x45Var10, x45Var11, x45Var12, x45Var13, x45Var14, x45Var15, x45Var16, x45Var17, x45Var18, x45Var19, x45Var20, x45Var21, x45Var22, x45Var23, x45Var24, x45Var25, x45Var26};
    }

    public x45() {
        this.c = R.drawable.tabs_link_24;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static x45 valueOf(String str) {
        return (x45) Enum.valueOf(x45.class, str);
    }

    public static x45[] values() {
        return (x45[]) U.clone();
    }

    public x45(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public x45(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public x45(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
