// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wj9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final fm E;
    public final fm F;
    public final fm G;
    public final fm H;
    public final fm I;
    public final gn J;
    public final gn K;
    public final gn L;
    public final gn M;
    public final gn N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public rxb T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public vj9[] a0;
    public float b0;
    public boolean c0;
    public lh6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public om t;
    public om u;
    public long v;
    public long w;
    public int x;
    public int y;
    public int z;
    public final RectF a = new RectF();
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(3);
    public final Matrix d = new Matrix();
    public final float[] e = new float[8];
    private final Path f = new Path();
    public final Paint g = new Paint();
    public int q = 0;
    public float r = 1.0f;

    public wj9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new id(this, (byte) 14));
        }
        f73 f73Var = f73.h;
        this.E = new fm(view, 400L, f73Var, 0);
        this.F = new fm(view, 400L, f73Var, 0);
        this.G = new fm(view, 400L, f73Var, 0);
        this.H = new fm(view, 400L, f73Var, 0);
        this.I = new fm(view, 400L, f73Var, 0);
        this.J = new gn(view, 0L, 400L, f73Var);
        this.K = new gn(view, 0L, 400L, f73Var);
        this.L = new gn(view, 0L, 440L, f73Var);
        this.M = new gn(view, 0L, 320L, f73Var);
        this.N = new gn(view, 0L, 320L, f73Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(xa7 xa7Var, TLRPC.User user, TLRPC.Chat chat, rxb rxbVar, int i) {
        fm fmVar;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        TLRPC.MessageFwdHeader messageFwdHeader;
        xa7 xa7Var2;
        TLRPC.Message message2;
        int F;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Peer peer;
        int f;
        TLRPC.PeerColor peerColor;
        TLRPC.Message message3;
        TLRPC.PeerColor peerColor2;
        TLRPC.MessageFwdHeader messageFwdHeader3;
        int u0;
        TLRPC.Message message4;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.User user2 = user;
        this.R = false;
        boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
        if (xa7Var != null && !xa7Var.Q3() && i != 2 && (tL_peerColorCollectible = xa7Var.g1) != null) {
            return l(xa7Var, tL_peerColorCollectible, rxbVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = xa7Var != null && xa7Var.s4();
        fm fmVar2 = this.I;
        if (xa7Var == null) {
            this.R = true;
            this.S = i;
            this.T = rxbVar;
            this.U = xyb.b;
            this.j = false;
            this.i = false;
            int u02 = vxb.u0(vxb.Fd, rxbVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = vxb.p1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = vxb.u0(vxb.Hd, rxbVar);
            this.y = u03;
            return fmVar2.a(u03, false);
        }
        int i3 = xa7Var.K1;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        tL_peerColorCollectible2 = null;
        if (i != 4 || (message4 = xa7Var.k) == null || xa7.o1(message4) == null || !(xa7.o1(xa7Var.k) instanceof TLRPC.TL_messageMediaContact)) {
            fmVar = fmVar2;
            if (i != 0 && (xa7Var.e1 >= 0 || (xa7Var.k != null && (((xa7Var.r3() || ri3.B(xa7.B0(xa7Var.k))) && user2 != null) || ((xa7Var.p3() && chat != null) || (((message3 = xa7Var.k) != null && (messageFwdHeader3 = message3.fwd_from) != null && messageFwdHeader3.from_id != null) || (xa7Var.s4() && (peerColor2 = xa7Var.Z0) != null && peerColor2.color != -1))))))) {
                int i4 = xa7Var.e1;
                if (i4 < 0) {
                    if (!xa7Var.s4() || (peerColor = xa7Var.Z0) == null || (f = peerColor.color) == -1) {
                        TLRPC.Message message5 = xa7Var.k;
                        if (message5 != null && (messageFwdHeader2 = message5.fwd_from) != null && (peer = messageFwdHeader2.from_id) != null) {
                            long n = ri3.n(peer);
                            if (n < 0) {
                                TLRPC.Chat M0 = ij7.s1(i3).M0(Long.valueOf(-n));
                                if (!xa7Var.Q3() && i != 2 && M0 != null) {
                                    TLRPC.PeerColor peerColor3 = M0.color;
                                    if (peerColor3 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor3, rxbVar);
                                    }
                                }
                                f = M0 != null ? bf2.F(M0) : 5;
                                if (i == 3) {
                                    this.v = bf2.G(M0);
                                }
                            } else {
                                TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(n));
                                if (!xa7Var.Q3() && i != 2 && X1 != null) {
                                    TLRPC.PeerColor peerColor4 = X1.color;
                                    if (peerColor4 instanceof TLRPC.TL_peerColorCollectible) {
                                        return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor4, rxbVar);
                                    }
                                }
                                f = X1 != null ? klc.f(X1) : 5;
                                if (i == 3) {
                                    this.v = klc.g(X1);
                                }
                            }
                        } else if (ri3.B(xa7.B0(message5)) && user2 != null) {
                            TLRPC.User f2 = xa7Var.Q3() ? wkc.h(i3).f() : user2;
                            if (f2 != null) {
                                user2 = f2;
                            }
                            if (!xa7Var.Q3() && i != 2) {
                                TLRPC.PeerColor peerColor5 = user2.color;
                                if (peerColor5 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor5, rxbVar);
                                }
                            }
                            i4 = klc.f(user2);
                            if (i == 3) {
                                this.v = klc.g(user2);
                            }
                        } else if (xa7Var.r3() && user2 != null) {
                            if (!xa7Var.Q3() && i != 2) {
                                TLRPC.PeerColor peerColor6 = user2.color;
                                if (peerColor6 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor6, rxbVar);
                                }
                            }
                            i4 = klc.f(user2);
                            if (i == 3) {
                                this.v = klc.g(user2);
                            }
                        } else if (!xa7Var.p3() || chat == null) {
                            i4 = 0;
                        } else {
                            if (!xa7Var.Q3() && i != 2) {
                                TLRPC.PeerColor peerColor7 = chat.color;
                                if (peerColor7 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor7, rxbVar);
                                }
                            }
                            if (chat.signature_profiles) {
                                long a1 = xa7Var.a1();
                                if (a1 >= 0) {
                                    TLRPC.User X12 = ij7.s1(i3).X1(Long.valueOf(a1));
                                    F = klc.f(X12);
                                    if (i == 3) {
                                        this.v = klc.g(X12);
                                    }
                                } else {
                                    TLRPC.Chat M02 = ij7.s1(i3).M0(Long.valueOf(-a1));
                                    F = bf2.F(M02);
                                    if (i == 3) {
                                        this.v = bf2.G(M02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = bf2.F(chat);
                                if (i == 3) {
                                    this.v = bf2.G(chat);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = peerColor.background_emoji_id;
                    }
                    i4 = f;
                }
                m(xa7Var, i4, rxbVar);
                this.x = vxb.p1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (xa7Var.e1 < 0 && ((message = xa7Var.k) == null || xa7Var.C == null || (messageReplyHeader = message.reply_to) == null || (!((messageFwdHeader = messageReplyHeader.reply_from) == null || TextUtils.isEmpty(messageFwdHeader.from_name)) || (message2 = (xa7Var2 = xa7Var.C).k) == null || message2.from_id == null || !(xa7Var2.r3() || ri3.B(xa7.B0(xa7Var.k)) || xa7Var.C.p3()))))) {
                this.i = false;
                this.j = false;
                int u04 = vxb.u0(vxb.Fd, rxbVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = vxb.p1(0.1f, u04);
                this.y = vxb.u0(vxb.Hd, rxbVar);
            } else {
                int i5 = xa7Var.e1;
                if (i5 < 0) {
                    boolean B = ri3.B(xa7.B0(xa7Var.C.k));
                    xa7 xa7Var3 = xa7Var.C;
                    if (B) {
                        if (xa7Var3.Q3()) {
                            user2 = wkc.h(xa7Var.C.K1).f();
                        }
                        if (user2 != null) {
                            i5 = klc.f(user2);
                            this.v = klc.g(user2);
                        }
                        i5 = 0;
                    } else if (xa7Var3.r3()) {
                        TLRPC.User X13 = ij7.s1(i3).X1(Long.valueOf(xa7Var.C.k.from_id.user_id));
                        if (!xa7Var.Q3() && i != 2 && X13 != null) {
                            TLRPC.PeerColor peerColor8 = X13.color;
                            if (peerColor8 instanceof TLRPC.TL_peerColorCollectible) {
                                return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor8, rxbVar);
                            }
                        }
                        if (X13 != null) {
                            TLRPC.PeerColor peerColor9 = X13.color;
                            if (peerColor9 instanceof TLRPC.TL_peerColorCollectible) {
                                tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor9;
                            }
                        }
                        if (X13 != null) {
                            i5 = klc.f(X13);
                            this.v = klc.g(X13);
                        }
                        i5 = 0;
                    } else {
                        if (xa7Var.C.p3()) {
                            TLRPC.Chat M03 = ij7.s1(i3).M0(Long.valueOf(xa7Var.C.k.from_id.channel_id));
                            if (!xa7Var.Q3() && i != 2 && M03 != null) {
                                TLRPC.PeerColor peerColor10 = M03.color;
                                if (peerColor10 instanceof TLRPC.TL_peerColorCollectible) {
                                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor10, rxbVar);
                                }
                            }
                            if (M03 != null) {
                                TLRPC.PeerColor peerColor11 = M03.color;
                                if (peerColor11 instanceof TLRPC.TL_peerColorCollectible) {
                                    tL_peerColorCollectible2 = (TLRPC.TL_peerColorCollectible) peerColor11;
                                }
                            }
                            if (M03 != null) {
                                i5 = bf2.F(M03);
                                this.v = bf2.G(M03);
                            }
                        }
                        i5 = 0;
                    }
                }
                TLRPC.TL_peerColorCollectible tL_peerColorCollectible3 = tL_peerColorCollectible2;
                m(xa7Var.C, i5, rxbVar);
                if (tL_peerColorCollectible3 != null) {
                    ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible3.flags & 2) == 0) ? tL_peerColorCollectible3.colors : tL_peerColorCollectible3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = tL_peerColorCollectible3.background_emoji_id;
                    this.w = tL_peerColorCollectible3.gift_emoji_id;
                }
                this.x = vxb.p1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = xa7.o1(xa7Var.k).user_id;
            TLRPC.User X14 = j != 0 ? ij7.s1(i3).X1(Long.valueOf(j)) : null;
            if (!xa7Var.Q3() && i != 2 && X14 != null) {
                TLRPC.PeerColor peerColor12 = X14.color;
                if (peerColor12 instanceof TLRPC.TL_peerColorCollectible) {
                    return l(xa7Var, (TLRPC.TL_peerColorCollectible) peerColor12, rxbVar);
                }
            }
            if (X14 != null) {
                i2 = klc.f(X14);
                fmVar = fmVar2;
                this.v = klc.g(X14);
            } else {
                fmVar = fmVar2;
                i2 = 0;
            }
            m(xa7Var, i2, rxbVar);
            this.x = vxb.p1(0.1f, this.z);
            this.y = this.z;
        }
        if (xa7Var.T5()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = vxb.u0(vxb.Id, rxbVar);
        } else if (xa7Var.Q3() || i == 2) {
            if (i != 2 || xa7Var.Q3()) {
                int i6 = vxb.Lb;
                Integer x0 = vxb.x0(i6, rxbVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = vxb.Mb;
                    }
                    u0 = vxb.u0(i6, rxbVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = vxb.u0(vxb.Yk, rxbVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = vxb.p1(0.2f, u0);
                this.A = vxb.p1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = vxb.p1(0.35f, u0);
            }
            this.x = vxb.p1(a ? 0.12f : 0.1f, this.B);
            int i7 = vxb.Nb;
            this.y = vxb.u0(i7, rxbVar);
            if (xa7Var.R2() && xa7Var.Q3()) {
                this.x = hp2.k(vxb.u0(vxb.Ia, rxbVar), hp2.k(vxb.u0(vxb.Fa, rxbVar), vxb.u0(vxb.oa, rxbVar)));
                this.y = vxb.x0(i7, rxbVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = xa7Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.u.a();
            }
        }
        om omVar2 = this.u;
        if (omVar2 != null) {
            omVar2.j(this.w, true);
        }
        this.C = h();
        return fmVar.a(this.y, false);
    }

    public final void b() {
        wj9 wj9Var;
        if (!this.R || this.U == xyb.b) {
            return;
        }
        try {
            wj9Var = this;
        } catch (Exception e) {
            e = e;
            wj9Var = this;
        }
        try {
            wj9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            wj9Var.R = false;
            zf4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(bm.M((int) Math.floor(doa.U0 / 3.0f)), bm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = bm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = bm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(bm.M((int) Math.floor(doa.U0 / 3.0f)), bm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        hm hmVar;
        float d;
        int i;
        om omVar;
        b();
        if (!z2) {
            int p1 = vxb.p1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(p1);
            float[] fArr = this.e;
            if (c8f.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        om omVar2 = this.t;
        if (omVar2 != null) {
            if (!this.c0) {
                Drawable drawable = omVar2.f[0];
                if ((drawable instanceof qm) && (hmVar = ((qm) drawable).k) != null && hmVar.C()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    d = this.L.d(z3);
                    if (d > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new vj9[]{new vj9(4.0f, -6.33f, 1.0f, 1.0f), new vj9(30.0f, 3.0f, 0.78f, 0.9f), new vj9(46.0f, -17.0f, 0.6f, 0.6f), new vj9(69.66f, -0.666f, 0.87f, 0.7f), new vj9(98.0f, -12.6f, 1.03f, 0.3f), new vj9(51.0f, 24.0f, 1.0f, 0.5f), new vj9(6.33f, 20.0f, 0.77f, 0.7f), new vj9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new vj9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - bm.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= bm.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + bm.M(21.0f));
                    om omVar3 = this.u;
                    if (omVar3 != null) {
                        omVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        vj9[] vj9VarArr = this.a0;
                        if (i2 >= vj9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (omVar = this.u) == null || this.w == 0) {
                            omVar = this.t;
                        }
                        vj9 vj9Var = vj9VarArr[i2];
                        if (!vj9Var.e || z) {
                            omVar.w = (int) ((omVar == this.u ? 1.0f : 0.3f) * 255.0f * vj9Var.d * this.r);
                            float M = max - bm.M(vj9Var.a);
                            float M2 = bm.M(vj9Var.b) + min;
                            float M3 = bm.M(10.0f) * vj9Var.c * d;
                            omVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            omVar.draw(canvas);
                        }
                        i2++;
                    }
                }
            }
            z3 = true;
            d = this.L.d(z3);
            if (d > 0.0f) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0182, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01a5, code lost:
    
        r19 = r19 + r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01a2, code lost:
    
        r10 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0244, code lost:
    
        if (r26.k.getHeight() == r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a0, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, float f) {
        float f2;
        float height;
        int M;
        int i;
        int i2;
        float f3;
        b();
        int floor = (int) Math.floor(doa.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(bm.M(3.0f), bm.M(floor << 1));
        int a = this.F.a(this.z, false);
        int p1 = vxb.p1(f, a);
        Paint paint = this.b;
        paint.setColor(p1);
        float d = this.M.d(this.W);
        float d2 = this.J.d(this.i);
        float d3 = this.K.d(this.j);
        RectF rectF2 = this.a;
        if (d > 0.0f && !this.i) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * 0.3f));
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f4 = rectF2.left;
            canvas.clipRect(f4, rectF2.top, bm.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, bm.M(f5), bm.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (bm.U1(0.0f, 1.0f - f73.i.getInterpolation(c4f.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top, rectF.left + bm.M(6.0f), (bm.U1(1.0f, 1.0f - f73.g.getInterpolation(c4f.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), d) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), paint);
            canvas.restore();
            View view = this.D;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (d2 <= 0.0f) {
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f6 = rectF2.left;
            canvas.clipRect(f6, rectF2.top, bm.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, bm.M(f7), bm.M(f7), paint);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        i();
        if (this.j) {
            height = rectF.height();
            f2 = 12.66f;
            int height2 = (int) rectF.height();
            M = bm.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = bm.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float e = ((((this.N.e(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * bm.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int p12 = vxb.p1(f, a);
        int k = hp2.k(vxb.p1(d2 * f, a2), p12);
        int k2 = this.j ? hp2.k(vxb.p1(f * d3, a3), p12) : 0;
        int round = Math.round(bm.O(6.33f));
        int max2 = Math.max(1, bm.M(3.0f));
        int M2 = this.j ? bm.M(18.99f) : bm.M(f2);
        Bitmap bitmap = this.k;
        Paint paint2 = this.c;
        if (bitmap != null && this.l == p12 && this.m == k && this.n == k2) {
            f3 = max;
            if (this.p == this.j) {
                if (this.o == round) {
                    if (bitmap.getWidth() == max2) {
                    }
                }
            }
        } else {
            f3 = max;
        }
        this.l = p12;
        this.m = k;
        this.n = k2;
        this.p = this.j;
        this.o = round;
        Bitmap bitmap2 = this.k;
        if (bitmap2 == null || bitmap2.getWidth() != max2 || this.k.getHeight() != M2) {
            Bitmap bitmap3 = this.k;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.k = Bitmap.createBitmap(max2, M2, Bitmap.Config.ARGB_8888);
            paint2.setShader(new BitmapShader(this.k, Shader.TileMode.CLAMP, Shader.TileMode.REPEAT));
        }
        Utilities.drawReplyLinePattern(this.k, p12, k, k2, round, this.j);
        Matrix matrix = this.d;
        matrix.setTranslate(0.0f, -e);
        paint2.getShader().setLocalMatrix(matrix);
        paint2.setAlpha(ov7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f8 = rectF2.left;
        canvas.clipRect(f8, rectF2.top, bm.M(3.0f) + f8, rectF2.bottom);
        float f9 = floor;
        canvas.drawRoundRect(rectF2, bm.M(f9), bm.M(f9), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        lh6 lh6Var;
        float max = Math.max(bm.M((int) Math.floor(doa.U0 / 3.0f)), bm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = bm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = bm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(bm.M((int) Math.floor(doa.U0 / 3.0f)), bm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((lh6Var = this.h) == null || !lh6Var.d())) {
            lh6 lh6Var2 = this.h;
            if (lh6Var2 != null) {
                lh6Var2.b = -1L;
                return;
            }
            return;
        }
        lh6 lh6Var3 = this.h;
        if (lh6Var3 == null) {
            lh6Var3 = new lh6();
            this.h = lh6Var3;
            lh6Var3.D = true;
            lh6Var3.t = 3.5f;
            lh6Var3.u = 0.5f;
        }
        lh6Var3.h(vxb.p1(0.1f, this.z), vxb.p1(0.3f, this.z), vxb.p1(0.3f, this.z), vxb.p1(1.25f, this.z));
        this.h.f(rectF);
        this.h.j(fArr);
        this.h.x.setStrokeWidth(bm.M(1.0f));
        this.h.setAlpha((int) (f4 * 255.0f));
        this.h.draw(canvas);
        View view = this.D;
        if (view != null) {
            view.invalidate();
        }
    }

    public final int h() {
        return this.V ? this.A : this.z;
    }

    public final void i() {
        long currentTimeMillis = System.currentTimeMillis();
        float d = this.M.d(this.W);
        this.X = (Math.min(30L, currentTimeMillis - this.Z) * d) + this.X;
        this.Y = (Math.min(30L, currentTimeMillis - this.Z) * d) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.f(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        om omVar = this.t;
        if (omVar != null) {
            omVar.d.e(true, 1.0f);
        }
    }

    public final int l(xa7 xa7Var, TLRPC.TL_peerColorCollectible tL_peerColorCollectible, rxb rxbVar) {
        boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
        int i = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (tL_peerColorCollectible.flags & 2) == 0) ? tL_peerColorCollectible.colors : tL_peerColorCollectible.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != tL_peerColorCollectible.collectible_id) {
            int f1 = xa7Var != null ? xa7Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = tL_peerColorCollectible.collectible_id;
            this.O = f1;
        }
        this.V = false;
        this.z = tL_peerColorCollectible.colors.get(0).intValue() | (-16777216);
        boolean z = arrayList.size() >= 2;
        this.i = z;
        if (z) {
            this.A = tL_peerColorCollectible.colors.get(1).intValue() | (-16777216);
        }
        boolean z2 = arrayList.size() >= 3;
        this.j = z2;
        if (z2) {
            this.B = tL_peerColorCollectible.colors.get(2).intValue() | (-16777216);
        }
        int i2 = i | (-16777216);
        this.y = i2;
        this.x = vxb.p1(0.1f, i2);
        long j = tL_peerColorCollectible.background_emoji_id;
        this.v = j;
        this.w = tL_peerColorCollectible.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.u.a();
            }
        }
        om omVar2 = this.u;
        if (omVar2 != null) {
            omVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(xa7 xa7Var, int i, rxb rxbVar) {
        if (rxbVar != null) {
            rxbVar.a();
        } else {
            vxb.h1();
        }
        if (this.P != i) {
            int f1 = xa7Var != null ? xa7Var.f1() : 0;
            if (f1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = f1;
        }
        if (i < 7) {
            int u0 = vxb.u0(vxb.l8[i], rxbVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        yi7 yi7Var = ij7.s1(xa7Var != null ? xa7Var.K1 : wkc.t0).H3;
        xi7 d = yi7Var != null ? yi7Var.d(i) : null;
        if (d == null) {
            int u02 = vxb.u0((xa7Var == null || !xa7Var.Q3()) ? vxb.Fd : vxb.Lb, rxbVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = d.e(0, rxbVar);
        this.A = d.e(1, rxbVar);
        int e = d.e(2, rxbVar);
        this.B = e;
        int i2 = this.A;
        int i3 = this.z;
        this.i = i2 != i3;
        boolean z = e != i3;
        this.j = z;
        if (z) {
            this.B = i2;
            this.A = e;
        }
    }

    public final int n(rxb rxbVar) {
        View view;
        this.R = false;
        int i = vxb.k7;
        this.y = vxb.u0(i, rxbVar);
        this.z = vxb.u0(i, rxbVar);
        this.i = false;
        this.j = false;
        this.x = vxb.p1(0.1f, vxb.u0(i, rxbVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new om(bm.M(20.0f), 13, view, false);
            if (!(view instanceof yd2) ? view.isAttachedToWindow() : ((yd2) view).O0) {
                this.t.a();
            }
        }
        om omVar = this.t;
        if (omVar != null && omVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        lh6 lh6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (lh6Var = this.h) != null) {
                lh6Var.c = -1L;
                lh6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            lh6 lh6Var2 = this.h;
            if (lh6Var2 != null) {
                lh6Var2.a();
            }
        }
        this.W = z;
    }

    public final void p(int i, boolean z) {
        this.R = false;
        this.V = false;
        this.j = false;
        this.i = false;
        this.B = i;
        this.A = i;
        this.z = i;
        this.x = vxb.p1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
