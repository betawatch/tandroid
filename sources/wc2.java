// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wc2 {
    public final boolean a;
    public final ImageReceiver b;
    public final rc0 c;
    public final RectF d;
    public final v51 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public hg0 k;
    public int l;
    public uc6 m;
    public boolean n;
    public final float[] o;

    public wc2(bd2 bd2Var, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(bd2Var);
        this.b = imageReceiver;
        this.c = new rc0((wqb) null);
        this.d = new RectF();
        this.e = new v51(bd2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.q0(hm.L(16.0f) / 2);
        if (bd2Var.O0) {
            imageReceiver.I();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int L = i - hm.L(22.0f);
        this.j = hm.L(16.0f);
        StaticLayout X2 = bd2.X2(L, bd2.Kd, str);
        this.f = X2;
        if (X2 != null) {
            int L2 = hm.L(4.0f) + bd2.N1(X2);
            L -= L2;
            this.j = mk9.w(6.0f, L2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            rc0 rc0Var = this.c;
            rc0Var.o(tLObject);
            imageReceiver.U(tLObject, rc0Var, null);
            L -= hm.L(21.0f);
            this.j = mk9.w(21.0f, this.f == null ? hm.L(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder O3 = bd2.O3(charSequence2);
        int i3 = i / 2;
        StaticLayout X22 = bd2.X2(L - (O3 == null ? 0 : hm.L(4.0f) + Math.min(i3, (int) Math.ceil(bd2.Ld.measureText(O3, 0, O3.length())))), textPaint, charSequence);
        this.g = X22;
        if (X22 != null) {
            int L3 = hm.L(4.0f) + bd2.N1(X22);
            L -= L3;
            this.j = ((this.f != null || this.i) ? 0 : hm.L(6.0f)) + L3 + this.j;
        }
        StaticLayout X23 = L > hm.L(24.0f) ? bd2.X2(Math.min(i3, L), bd2.Ld, O3) : null;
        this.h = X23;
        if (X23 == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= hm.L(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = hm.L(6.0f);
        }
        this.j = bd2.N1(this.h) + i2 + i4;
    }
}
