// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx1 implements bk, u56, nhc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qv7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vx1(gw1 gw1Var, db7 db7Var, tga tgaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = tgaVar;
        this.b = z;
        this.d = db7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = gw1Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        za7 za7Var = (za7) this.f;
        int i3 = ChatActivityEnterView.U7;
        chatActivityEnterView.e(document, str, this.e, za7Var, this.b, z, i, i2);
    }

    @Override // u56
    public final void a(String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        pu puVar = (pu) this.f;
        RectF rectF = ProfileActivity.s7;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !bn9.d0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || bf2.t0(chat)) && ("uk".equals(str) || "ru".equals(str)))));
        puVar.run();
    }

    @Override // nhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((tga) this.c).m0(this.b, (db7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (gw1) this.f);
    }

    public /* synthetic */ vx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, za7 za7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = za7Var;
        this.b = z;
    }

    public /* synthetic */ vx1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, pu puVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = puVar;
    }
}
