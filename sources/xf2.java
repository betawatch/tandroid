// default package

import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xf2 {
    public final boolean a;
    public final ImageReceiver b;
    public final le0 c;
    public final RectF d;
    public final t71 e;
    public StaticLayout f;
    public StaticLayout g;
    public StaticLayout h;
    public StaticLayout i;
    public boolean j;
    public int k;
    public int[] l;
    public int[] m;
    public boolean n;
    public int o;
    public int p;
    public float q;
    public k3a r;
    public int s;
    public ao6 t;
    public boolean u;
    public final float[] v;
    public final /* synthetic */ dg2 w;

    public xf2(dg2 dg2Var, boolean z) {
        this.w = dg2Var;
        ImageReceiver imageReceiver = new ImageReceiver(dg2Var);
        this.b = imageReceiver;
        this.c = new le0((z6c) null);
        this.d = new RectF();
        this.e = new t71(dg2Var);
        this.v = new float[8];
        this.a = z;
        imageReceiver.p0(cn.M(16.0f) / 2);
        if (dg2Var.R0) {
            imageReceiver.H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, TLObject tLObject, CharSequence charSequence, TextPaint textPaint, CharSequence charSequence2, int i, boolean z) {
        int i2;
        int F;
        boolean z2;
        boolean z3;
        SpannableStringBuilder e4;
        float f;
        int min;
        int i3;
        float f2;
        float f3;
        StaticLayout i32;
        int i4;
        boolean z4;
        StaticLayout staticLayout;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.UserProfilePhoto userProfilePhoto;
        CharSequence charSequence3 = charSequence;
        int M = i - (z ? 0 : cn.M(22.0f));
        int i5 = i - M;
        this.p = cn.M(16.0f);
        StaticLayout i33 = dg2.i3(M, dg2.He, str);
        this.f = i33;
        if (i33 != null) {
            int M2 = cn.M(4.0f) + dg2.Q1(i33);
            M -= M2;
            this.p = hd9.v(6.0f, M2, this.p);
        }
        boolean z5 = tLObject instanceof TLRPC.User;
        dg2 dg2Var = this.w;
        if (z5) {
            F = lvc.f((TLRPC.User) tLObject);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                i2 = 0;
                this.o = i2;
                z2 = this.a;
                z3 = tLObject == null && (!z2 ? TextUtils.isEmpty(charSequence3) : !(tLObject instanceof TLRPC.User) ? !(!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null || chatPhoto.photo_small == null) : !((userProfilePhoto = ((TLRPC.User) tLObject).photo) == null || userProfilePhoto.photo_small == null));
                this.n = z3;
                ImageReceiver imageReceiver = this.b;
                if (z3) {
                    imageReceiver.f();
                } else {
                    le0 le0Var = this.c;
                    le0Var.o(tLObject);
                    imageReceiver.T(tLObject, le0Var, null);
                    M -= cn.M(20.0f);
                    this.p = hd9.v(20.0f, this.f == null ? cn.M(6.0f) : 0, this.p);
                }
                e4 = dg2.e4(charSequence2);
                int i6 = i / 2;
                if (e4 != null) {
                    min = 0;
                    f = 6.0f;
                } else {
                    f = 6.0f;
                    min = Math.min(i6, (int) Math.ceil(dg2.Ge.measureText(e4, 0, e4.length())));
                }
                cg2 cg2Var = dg2Var.Q6;
                int i7 = (cg2Var == null || z2) ? ConnectionsManager.DEFAULT_DATACENTER_ID : (int) (i * 0.3f);
                if (e4 != null) {
                    min = 0;
                } else if (!z2 && cg2Var == null) {
                    min = Math.min(min, cn.M(48.0f));
                }
                if (z2 && charSequence3 != null && charSequence3.length() > 14) {
                    int i8 = 13;
                    if (Character.isLowSurrogate(charSequence3.charAt(13)) && Character.isHighSurrogate(charSequence3.charAt(12))) {
                        i8 = 12;
                    }
                    if (charSequence3 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence3;
                        f2 = 4.0f;
                        f3 = 20.0f;
                        Object[] spans = spanned.getSpans(0, charSequence3.length(), Object.class);
                        int length = spans.length;
                        int i9 = 0;
                        while (i9 < length) {
                            Object obj = spans[i9];
                            int i10 = M;
                            int spanStart = spanned.getSpanStart(obj);
                            int spanEnd = spanned.getSpanEnd(obj);
                            if (spanStart < i8 && spanEnd > i8) {
                                i8 = spanStart;
                            }
                            i9++;
                            M = i10;
                        }
                        i3 = M;
                    } else {
                        i3 = M;
                        f2 = 4.0f;
                        f3 = 20.0f;
                    }
                    while (true) {
                        if (i8 > 0) {
                            if (!Character.isWhitespace(charSequence3.charAt(i8 - 1))) {
                                charSequence3 = new SpannableStringBuilder(charSequence3.subSequence(0, i8)).append((char) 8230);
                                break;
                            }
                            i8--;
                        } else {
                            break;
                        }
                    }
                } else {
                    i3 = M;
                    f2 = 4.0f;
                    f3 = 20.0f;
                }
                i32 = dg2.i3(Math.min(i7, i3 - (e4 == null ? cn.M(f2) + min : 0)), textPaint, charSequence3);
                this.g = i32;
                if (i32 == null) {
                    int M3 = cn.M(f2) + dg2.Q1(i32);
                    i4 = i3 - M3;
                    this.p = ((this.f != null || this.n) ? 0 : cn.M(f)) + M3 + this.p;
                } else {
                    i4 = i3;
                }
                this.i = null;
                this.k = 0;
                z4 = z2 && dg2Var.Q6 == null && e4 != null && i4 > cn.M(24.0f);
                this.j = z4;
                if (z4) {
                    if (i4 > cn.M(24.0f)) {
                        TextPaint textPaint2 = dg2.Ge;
                        if (dg2Var.Q6 == null) {
                            i4 = Math.min(i6, i4);
                        }
                        staticLayout = dg2.i3(i4, textPaint2, e4);
                    } else {
                        staticLayout = null;
                    }
                    this.h = staticLayout;
                } else {
                    int M4 = this.n ? cn.M(f3) : 0;
                    StaticLayout staticLayout2 = this.g;
                    int Q1 = M4 + (staticLayout2 != null ? dg2.Q1(staticLayout2) + cn.M(f2) : 0);
                    this.k = Q1;
                    int i11 = i4 + Q1;
                    this.l = new int[]{Q1, 0};
                    int[] iArr = {0, Math.max(0, Math.min(jz6.z(12.0f, cn.M(60.0f), i5), i11 / 2))};
                    this.m = iArr;
                    StaticLayout v = dg2.v(e4, dg2.Ge, i11, this.l, iArr);
                    this.h = v;
                    if (v.getLineCount() > 1) {
                        this.i = this.h;
                    }
                }
                if (this.h != null) {
                    if (this.g == null && this.f == null) {
                        return;
                    }
                    this.p -= cn.M(f2);
                    return;
                }
                int M5 = this.p + ((this.f == null && !this.n && this.g == null) ? cn.M(f) : 0);
                boolean z6 = this.j;
                StaticLayout staticLayout3 = this.h;
                if (!z6) {
                    this.p = dg2.Q1(staticLayout3) + M5;
                    return;
                }
                int ceil = ((int) Math.ceil(staticLayout3.getLineWidth(0))) + M5;
                this.p = ceil;
                if (this.i != null) {
                    this.p = Math.max(ceil, (M5 - this.k) + ((int) Math.ceil(r3.getLineWidth(1))));
                    return;
                }
                return;
            }
            F = fh2.F((TLRPC.Chat) tLObject);
        }
        if (F < 7) {
            i2 = d7c.u0(d7c.l8[F], dg2Var.pc);
        } else {
            tp7 tp7Var = cq7.w1(dg2Var.g6).K3;
            sp7 d = tp7Var != null ? tp7Var.d(F) : null;
            i2 = d != null ? d.e(0, dg2Var.pc) : d7c.u0(d7c.zd, dg2Var.pc);
        }
        this.o = i2;
        z2 = this.a;
        if (tLObject == null) {
        }
        this.n = z3;
        ImageReceiver imageReceiver2 = this.b;
        if (z3) {
        }
        e4 = dg2.e4(charSequence2);
        int i62 = i / 2;
        if (e4 != null) {
        }
        cg2 cg2Var2 = dg2Var.Q6;
        if (cg2Var2 == null) {
        }
        if (e4 != null) {
        }
        if (z2) {
        }
        i3 = M;
        f2 = 4.0f;
        f3 = 20.0f;
        i32 = dg2.i3(Math.min(i7, i3 - (e4 == null ? cn.M(f2) + min : 0)), textPaint, charSequence3);
        this.g = i32;
        if (i32 == null) {
        }
        this.i = null;
        this.k = 0;
        if (z2) {
        }
        this.j = z4;
        if (z4) {
        }
        if (this.h != null) {
        }
    }
}
