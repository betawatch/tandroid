// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zs2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m28 c;

    public /* synthetic */ zs2(m28 m28Var, boolean z, byte b) {
        this.a = b;
        this.c = m28Var;
        this.b = z;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        w4b w4bVar;
        TLRPC.PhotoSize y;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                ht2 ht2Var = (ht2) m28Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    qt2.f(new w51((FrameLayout) ht2Var.b, ht2Var.K0), 1, z);
                    ht2Var.m1.E(0);
                    break;
                } else {
                    boolean equals = TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text);
                    ViewGroup viewGroup = ht2Var.b;
                    if (!equals) {
                        g09.v((FrameLayout) viewGroup, ht2Var.K0, tL_error, false);
                        break;
                    } else {
                        qt2.f(new w51((FrameLayout) viewGroup, ht2Var.K0), 2, z);
                        ht2Var.m1.E(0);
                        break;
                    }
                }
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) m28Var;
                Integer num = (Integer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                RectF rectF = ProfileActivity.o7;
                if (!profileActivity.i2()) {
                    if (w51.a(profileActivity)) {
                        if (num.intValue() == 1) {
                            w51.l(null, profileActivity, z).j();
                        } else if (num.intValue() == 2) {
                            w51.l(cm3.s(profileActivity.h1), profileActivity, z).j();
                        } else if (tL_error2 != null) {
                            w51.e0(tL_error2);
                        }
                    }
                    w94 w94Var = profileActivity.b2;
                    if (w94Var != null) {
                        w94Var.j();
                        break;
                    }
                }
                break;
            default:
                nub nubVar = (nub) m28Var;
                Bitmap bitmap = (Bitmap) obj2;
                int i2 = nubVar.c;
                if (obj != null && nubVar.t2 == null && !nubVar.a0 && nubVar.I()) {
                    if (!z) {
                        nubVar.i0(false, true);
                        nubVar.U0.a(nubVar.S1);
                        im9 im9Var = nubVar.S0;
                        boolean z2 = nubVar.S1 == 1;
                        im9Var.r0 = -1.0f;
                        im9Var.s0 = z2;
                        im9Var.invalidate();
                        nubVar.d(false);
                        boolean z3 = obj instanceof f17;
                        if (!z3) {
                            if (obj instanceof vqb) {
                                vqb vqbVar = (vqb) obj;
                                if (vqbVar.L == null && !vqbVar.v()) {
                                    nubVar.i1.c("Failed to load draft");
                                    wp7.w1(i2).S1().w.b(vqbVar);
                                    break;
                                } else {
                                    vqbVar.J0 = nubVar.z0;
                                    vqbVar.K0 = nubVar.A0;
                                    nubVar.S1 = vqbVar.K ? 1 : 0;
                                    vqbVar.M0 = bitmap;
                                    nubVar.P1 = false;
                                    nubVar.E0.n(vqbVar);
                                    nubVar.O1 = vqbVar;
                                    if (z3) {
                                        ssb.a(i2, vqbVar);
                                    }
                                    nubVar.J(1, true);
                                }
                            }
                        } else {
                            f17 f17Var = (f17) obj;
                            if (f17Var.b && !f17Var.d()) {
                                i = 1;
                            }
                            nubVar.S1 = i;
                            vqb l = vqb.l(f17Var);
                            l.M0 = bitmap;
                            l.J0 = nubVar.z0;
                            l.K0 = nubVar.A0;
                            l.z();
                            nubVar.P1 = true;
                            if (nubVar.E0.i()) {
                                nubVar.K1 = null;
                                l.P = 1.0f;
                                if (nubVar.E0.l(l)) {
                                    nubVar.O1 = vqb.a(nubVar.E0.getLayout(), nubVar.E0.getContent());
                                }
                                nubVar.m0(true);
                            } else {
                                l.A();
                                nubVar.O1 = l;
                                if (z3) {
                                    ssb.a(i2, l);
                                }
                                nubVar.J(1, true);
                            }
                        }
                    } else if (nubVar.O1 != null) {
                        nubVar.t();
                        nubVar.O1.j = true;
                        if (obj instanceof f17) {
                            rtb rtbVar = nubVar.z1;
                            rtbVar.U(rtbVar.b0(((f17) obj).I, false));
                        } else if (obj instanceof TLObject) {
                            rtb rtbVar2 = nubVar.z1;
                            TLObject tLObject = (TLObject) obj;
                            rtbVar2.V1 = true;
                            oc8 oc8Var = rtbVar2.v0;
                            float f = (!(tLObject instanceof TLRPC.Photo) || (y = gk4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false)) == null) ? 1.0f : y.w / y.h;
                            if (f > 1.0f) {
                                float floor = (float) Math.floor(Math.max(rtbVar2.x1, oc8Var.getMeasuredWidth()) * 0.5d);
                                w4bVar = new w4b(floor, floor / f);
                            } else {
                                float floor2 = (float) Math.floor(Math.max(rtbVar2.y1, oc8Var.getMeasuredHeight()) * 0.5d);
                                w4bVar = new w4b(f * floor2, floor2);
                            }
                            np8 np8Var = new np8(rtbVar2.getContext(), rtbVar2.V(), w4bVar, tLObject);
                            np8Var.setDelegate(rtbVar2);
                            oc8Var.addView(np8Var);
                            rtbVar2.W();
                            rtbVar2.U(np8Var);
                        }
                        nubVar.d(false);
                    }
                    j35 j35Var = nubVar.Q0;
                    if (j35Var != null) {
                        nubVar.p2 = j35Var.e.d0();
                        nubVar.q2 = nubVar.Q0.getSelectedAlbum();
                        break;
                    }
                }
                break;
        }
    }
}
