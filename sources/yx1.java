// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yx1 implements Runnable {
    public final /* synthetic */ n57 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TL_keyboard.KeyboardButtonProto c;
    public final /* synthetic */ n57 d;
    public final /* synthetic */ w8d e;
    public final /* synthetic */ ChatActivityEnterView f;

    public yx1(ChatActivityEnterView chatActivityEnterView, n57 n57Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, n57 n57Var2, w8d w8dVar) {
        this.f = chatActivityEnterView;
        this.a = n57Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = n57Var2;
        this.e = w8dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        TLObject e;
        String str3;
        String str4;
        LaunchActivity launchActivity;
        String I1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        ku1 ku1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() > pm.M(20.0f) || chatActivityEnterView.a1()) {
            chatActivityEnterView.R0(false);
            pm.x1(chatActivityEnterView);
            pm.i3(this, 150L);
            return;
        }
        if (ku1Var == null) {
            return;
        }
        int i = chatActivityEnterView.U;
        long j = this.a.k.dialog_id;
        TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
        if (keyboardButtonProto instanceof v7c) {
            str2 = ((v7c) keyboardButtonProto).text;
        } else if (keyboardButtonProto instanceof q7c) {
            str2 = ((q7c) keyboardButtonProto).text;
        } else if (keyboardButtonProto instanceof qkc) {
            qrc qrcVar = ((qkc) keyboardButtonProto).text;
            if (qrcVar instanceof psc) {
                str2 = ((psc) qrcVar).text_plain;
            }
            str2 = null;
        } else if (keyboardButtonProto instanceof yrc) {
            qrc qrcVar2 = ((yrc) keyboardButtonProto).text;
            if (qrcVar2 instanceof psc) {
                str2 = ((psc) qrcVar2).text_plain;
            }
            str2 = null;
        } else {
            str = null;
            e = ovd.e(keyboardButtonProto);
            if (!(e instanceof ixb)) {
                str4 = ((ixb) e).url;
            } else if (e instanceof jxb) {
                str4 = ((jxb) e).url;
            } else if (e instanceof lxb) {
                str4 = ((lxb) e).url;
            } else {
                if (!(e instanceof pib)) {
                    str3 = null;
                    boolean d = ovd.d(keyboardButtonProto, pib.class);
                    n57 n57Var = this.d;
                    g8g b = g8g.b(i, j, this.b, str, str3, d ? 1 : 0, n57Var != null ? n57Var.k.id : 0, ku1Var == null ? 0L : ku1Var.t7(), null, false, null, null, 0, false, false);
                    launchActivity = LaunchActivity.N1;
                    if (launchActivity == null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
                        pq0 pq0Var = chatActivityEnterView.p0;
                        if (pq0Var != null) {
                            pq0Var.setOpened(false);
                            return;
                        }
                        return;
                    }
                    w8d w8dVar = this.e;
                    I1 = w8dVar != null ? rd7.w1(chatActivityEnterView.U).I1(w8dVar.restriction_reason) : null;
                    if (!TextUtils.isEmpty(I1)) {
                        rd7.w1(chatActivityEnterView.U);
                        rd7.k5(I1, ku1Var);
                        return;
                    } else {
                        xx0 xx0Var = new xx0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                        xx0Var.p0 = chatActivityEnterView.G3;
                        xx0Var.x(ku1Var, b);
                        xx0Var.show();
                        return;
                    }
                }
                str4 = ((pib) e).url;
            }
            str3 = str4;
            boolean d2 = ovd.d(keyboardButtonProto, pib.class);
            n57 n57Var2 = this.d;
            g8g b2 = g8g.b(i, j, this.b, str, str3, d2 ? 1 : 0, n57Var2 != null ? n57Var2.k.id : 0, ku1Var == null ? 0L : ku1Var.t7(), null, false, null, null, 0, false, false);
            launchActivity = LaunchActivity.N1;
            if (launchActivity == null) {
            }
            w8d w8dVar2 = this.e;
            I1 = w8dVar2 != null ? rd7.w1(chatActivityEnterView.U).I1(w8dVar2.restriction_reason) : null;
            if (!TextUtils.isEmpty(I1)) {
            }
        }
        str = str2;
        e = ovd.e(keyboardButtonProto);
        if (!(e instanceof ixb)) {
        }
        str3 = str4;
        boolean d22 = ovd.d(keyboardButtonProto, pib.class);
        n57 n57Var22 = this.d;
        g8g b22 = g8g.b(i, j, this.b, str, str3, d22 ? 1 : 0, n57Var22 != null ? n57Var22.k.id : 0, ku1Var == null ? 0L : ku1Var.t7(), null, false, null, null, 0, false, false);
        launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
        }
        w8d w8dVar22 = this.e;
        I1 = w8dVar22 != null ? rd7.w1(chatActivityEnterView.U).I1(w8dVar22.restriction_reason) : null;
        if (!TextUtils.isEmpty(I1)) {
        }
    }
}
