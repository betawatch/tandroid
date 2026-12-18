// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class we2 {
    public final boolean a;
    public final ImageReceiver b;
    public final ld0 c;
    public final RectF d;
    public final v61 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public boolean i;
    public int j;
    public w2a k;
    public int l;
    public um6 m;
    public boolean n;
    public final float[] o;
    public final /* synthetic */ bf2 p;

    public we2(bf2 bf2Var, boolean z) {
        this.p = bf2Var;
        ImageReceiver imageReceiver = new ImageReceiver(bf2Var);
        this.b = imageReceiver;
        this.c = new ld0((f6c) null);
        this.d = new RectF();
        this.e = new v61(bf2Var);
        this.o = new float[8];
        this.a = z;
        imageReceiver.p0(cm.M(16.0f) / 2);
        if (bf2Var.R0) {
            imageReceiver.H();
        }
    }

    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int M = i - cm.M(22.0f);
        this.j = cm.M(16.0f);
        StaticLayout a3 = bf2.a3(M, bf2.oe, str);
        this.f = a3;
        if (a3 != null) {
            int M2 = cm.M(4.0f) + bf2.N1(a3);
            M -= M2;
            this.j = le9.w(6.0f, M2, this.j);
        }
        int i2 = 0;
        boolean z = tLObject != null && (!(tLObject instanceof TLRPC.User) ? !(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null : (userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null);
        this.i = z;
        StaticLayout staticLayout = null;
        ImageReceiver imageReceiver = this.b;
        if (z) {
            ld0 ld0Var = this.c;
            ld0Var.o(tLObject);
            imageReceiver.T(tLObject, ld0Var, null);
            M -= cm.M(21.0f);
            this.j = le9.w(21.0f, this.f == null ? cm.M(6.0f) : 0, this.j);
        } else {
            imageReceiver.f();
        }
        SpannableStringBuilder V3 = bf2.V3(charSequence2);
        int i3 = i / 2;
        StaticLayout a32 = bf2.a3(M - (V3 == null ? 0 : cm.M(4.0f) + Math.min(i3, (int) Math.ceil(bf2.pe.measureText(V3, 0, V3.length())))), textPaint, charSequence);
        this.g = a32;
        if (a32 != null) {
            int M3 = cm.M(4.0f) + bf2.N1(a32);
            M -= M3;
            this.j = ((this.f != null || this.i) ? 0 : cm.M(6.0f)) + M3 + this.j;
        }
        if (M > cm.M(24.0f)) {
            TextPaint textPaint2 = bf2.pe;
            if (this.p.Q6 == null) {
                M = Math.min(i3, M);
            }
            staticLayout = bf2.a3(M, textPaint2, V3);
        }
        this.h = staticLayout;
        if (staticLayout == null) {
            if (this.g == null && this.f == null) {
                return;
            }
            this.j -= cm.M(4.0f);
            return;
        }
        int i4 = this.j;
        if (this.f == null && !this.i && this.g == null) {
            i2 = cm.M(6.0f);
        }
        this.j = bf2.N1(this.h) + i2 + i4;
    }
}
