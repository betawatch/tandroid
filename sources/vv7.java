// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vv7 extends py0 {
    public static final /* synthetic */ int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final x76 W1;
    public final rqe X1;
    public final x76 Y1;
    public final TextView Z1;
    public final e61 a2;
    public final e61 b2;
    public x55 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final rv7 k2;
    public int l2;
    public ph6 m2;
    public final rv7 n2;
    public int o2;
    public m0f p2;
    public Runnable q2;
    public xjf r2;
    public Runnable s2;
    public xjf t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public xjf w2;
    public boolean x2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [ave, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public vv7(Context context, int i, cwc cwcVar, ave aveVar) {
        super(context, aveVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.k2 = new rv7(this, (byte) 0);
        byte b2 = 2;
        this.n2 = new rv7(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        D();
        this.R1.setLayoutParams(new l89(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / pm.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, f2i.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        fwe.s(imageView, eve.g6, aveVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(eve.d0(eve.u0(eve.c6, aveVar), 1, -1));
        imageView.setContentDescription(md6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: tv7
            public final /* synthetic */ vv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vv7 vv7Var = this.b;
                switch (b3) {
                    case 0:
                        vv7Var.dismiss();
                        break;
                    case 1:
                        if (!vv7Var.f2) {
                            vv7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!vv7Var.f2 && !vv7Var.j2 && vv7Var.c2 != null) {
                            if (vv7Var.d2 == null) {
                                vv7Var.W0();
                                break;
                            } else {
                                vv7Var.j2 = true;
                                vv7Var.b2.setLoading(true);
                                pm.i3(vv7Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, f2i.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (cwcVar != null) {
            v00 v00Var = new v00(context, i, aveVar, b2);
            if (nva.i(cwcVar.attributes, qwc.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            v00Var.h(cwcVar, false, false, false, z, false);
            v00Var.setImageSize(pm.M(90.0f));
            v00Var.N.setVisibility(8);
            frameLayout.addView(v00Var, f2i.d(jq7.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = eve.A6;
        TextView b3 = wdi.b(context, 20.0f, i3, r12, r13);
        this.V1 = b3;
        b3.setGravity(17);
        this.R1.addView(b3, f2i.t(-1, -2, 17, 32, cwcVar == null ? 20 : 0, 32, 0));
        x76 x76Var = new x76(context, aveVar);
        this.W1 = x76Var;
        x76Var.setTextSize(r12, 15.0f);
        x76Var.setGravity(17);
        fwe.X(x76Var, i3, aveVar);
        fwe.G(x76Var, eve.D6, aveVar);
        this.R1.addView(x76Var, f2i.t(-1, -2, 17, 32, 8, 32, 0));
        rqe rqeVar = new rqe(context, aveVar);
        this.X1 = rqeVar;
        rqeVar.n = 0.4f;
        rqeVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(rqeVar, f2i.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        x76 x76Var2 = new x76(context, aveVar);
        this.Y1 = x76Var2;
        x76Var2.setTextSize(r12, 15.0f);
        x76Var2.setGravity(17);
        fwe.X(x76Var2, i3, aveVar);
        x76Var2.setVisibility(i2);
        this.R1.addView(x76Var2, f2i.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b4 = wdi.b(context, 14.0f, eve.s6, false, r13);
        this.Z1 = b4;
        b4.setGravity(17);
        this.R1.addView(b4, f2i.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        fwe.h(eve.b5, aveVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        e61 e61Var = new e61(aveVar, context, false);
        this.a2 = e61Var;
        e61Var.f();
        e61Var.setBackground(eve.Z(pm.M(24.0f), eve.q1(0.07f, eve.u0(i3, aveVar))));
        e61Var.setTextColorKey(i3);
        e61Var.i(md6.M0(2131752532, r13), false, r12);
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: tv7
            public final /* synthetic */ vv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = r12;
                vv7 vv7Var = this.b;
                switch (b32) {
                    case 0:
                        vv7Var.dismiss();
                        break;
                    case 1:
                        if (!vv7Var.f2) {
                            vv7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!vv7Var.f2 && !vv7Var.j2 && vv7Var.c2 != null) {
                            if (vv7Var.d2 == null) {
                                vv7Var.W0();
                                break;
                            } else {
                                vv7Var.j2 = true;
                                vv7Var.b2.setLoading(true);
                                pm.i3(vv7Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(e61Var, f2i.m(1.0f, 0, 48, 0, 6, 0));
        e61 e61Var2 = new e61(aveVar, context, r12);
        this.b2 = e61Var2;
        e61Var2.f();
        e61Var2.i(md6.M0(2131751740, r13), false, r12);
        final byte b5 = 2;
        e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: tv7
            public final /* synthetic */ vv7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                vv7 vv7Var = this.b;
                switch (b32) {
                    case 0:
                        vv7Var.dismiss();
                        break;
                    case 1:
                        if (!vv7Var.f2) {
                            vv7Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!vv7Var.f2 && !vv7Var.j2 && vv7Var.c2 != null) {
                            if (vv7Var.d2 == null) {
                                vv7Var.W0();
                                break;
                            } else {
                                vv7Var.j2 = true;
                                vv7Var.b2.setLoading(true);
                                pm.i3(vv7Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(e61Var2, f2i.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, f2i.d(-1, 48.0f, jq7.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, f2i.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, f2i.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        a89 a89Var = this.m1;
        a89Var.setPadding(a89Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), pm.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, ave aveVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = md6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = ww7.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        String M0 = md6.M0(2131742409, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = a0;
        alertDialog$Builder.g(md6.M0(2131742407, null), null);
        alertDialog$Builder.j(md6.M0(2131742251, null), new xg((Object) context, i, (Object) aveVar, (byte) 11));
        alertDialog$Builder.o();
        return false;
    }

    public final void V0() {
        if (this.f2 || this.h2) {
            return;
        }
        if (this.l2 <= 0 || ConnectionsManager.getInstance(this.a).getCurrentTime() < this.l2) {
            X0();
            return;
        }
        dismiss();
        ph6 ph6Var = this.m2;
        if (ph6Var != null) {
            ph6Var.run();
        }
    }

    public final void W0() {
        if (this.f2 || this.c2 == null) {
            return;
        }
        if (this.l2 > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.l2) {
            V0();
            return;
        }
        xjf xjfVar = this.w2;
        e61 e61Var = this.b2;
        final byte b = 1;
        if (xjfVar != null && !this.x2) {
            this.f2 = true;
            e61Var.setLoading(true);
            final byte b2 = 2;
            this.w2.a(new xjf(this) { // from class: sv7
                public final /* synthetic */ vv7 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b3 = b2;
                    vv7 vv7Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                vv7Var.g2 = true;
                                m0f m0fVar = vv7Var.p2;
                                if (m0fVar != null) {
                                    m0fVar.run();
                                    break;
                                }
                            } else {
                                vv7Var.f2 = false;
                                vv7Var.b2.setLoading(false);
                                if (vv7Var.t2 != null && !c.P(str)) {
                                    vv7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (vv7Var.g2) {
                                if (!bool.booleanValue()) {
                                    vv7Var.g2 = false;
                                    vv7Var.f2 = false;
                                    vv7Var.b2.setLoading(false);
                                    if (!vv7Var.c2.m) {
                                        xjf xjfVar2 = vv7Var.t2;
                                        if (xjfVar2 != null) {
                                            xjfVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        vv7Var.h2 = true;
                                        vv7Var.dismiss();
                                        xjf xjfVar3 = vv7Var.t2;
                                        if (xjfVar3 != null) {
                                            xjfVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!vv7Var.h2) {
                                        vv7Var.h2 = true;
                                        vv7Var.g2 = false;
                                        vv7Var.f2 = false;
                                        vv7Var.dismiss();
                                        Runnable runnable = vv7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!vv7Var.i2) {
                                        vv7Var.i2 = true;
                                        Runnable runnable2 = vv7Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            xjf xjfVar4 = vv7Var.r2;
                            if (xjfVar4 != null) {
                                xjfVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            x55 x55Var = (x55) obj;
                            vv7Var.f2 = false;
                            vv7Var.b2.setLoading(false);
                            if (x55Var != null && !vv7Var.h2 && !vv7Var.L) {
                                vv7Var.c2 = x55Var;
                                vv7Var.x2 = true;
                                vv7Var.W0();
                                vv7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        x55 x55Var = this.c2.f;
        c cVar = this.U1;
        long j = (x55Var == null || !cVar.Q()) ? this.c2.b + this.e2 : this.c2.f.b;
        final byte b3 = 0;
        if (cVar.C() >= j) {
            this.f2 = true;
            e61Var.setLoading(true);
            cVar.w0(this.c2, new xjf(this) { // from class: sv7
                public final /* synthetic */ vv7 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b32 = b3;
                    vv7 vv7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                vv7Var.g2 = true;
                                m0f m0fVar = vv7Var.p2;
                                if (m0fVar != null) {
                                    m0fVar.run();
                                    break;
                                }
                            } else {
                                vv7Var.f2 = false;
                                vv7Var.b2.setLoading(false);
                                if (vv7Var.t2 != null && !c.P(str)) {
                                    vv7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (vv7Var.g2) {
                                if (!bool.booleanValue()) {
                                    vv7Var.g2 = false;
                                    vv7Var.f2 = false;
                                    vv7Var.b2.setLoading(false);
                                    if (!vv7Var.c2.m) {
                                        xjf xjfVar2 = vv7Var.t2;
                                        if (xjfVar2 != null) {
                                            xjfVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        vv7Var.h2 = true;
                                        vv7Var.dismiss();
                                        xjf xjfVar3 = vv7Var.t2;
                                        if (xjfVar3 != null) {
                                            xjfVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!vv7Var.h2) {
                                        vv7Var.h2 = true;
                                        vv7Var.g2 = false;
                                        vv7Var.f2 = false;
                                        vv7Var.dismiss();
                                        Runnable runnable = vv7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!vv7Var.i2) {
                                        vv7Var.i2 = true;
                                        Runnable runnable2 = vv7Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            xjf xjfVar4 = vv7Var.r2;
                            if (xjfVar4 != null) {
                                xjfVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            x55 x55Var2 = (x55) obj;
                            vv7Var.f2 = false;
                            vv7Var.b2.setLoading(false);
                            if (x55Var2 != null && !vv7Var.h2 && !vv7Var.L) {
                                vv7Var.c2 = x55Var2;
                                vv7Var.x2 = true;
                                vv7Var.W0();
                                vv7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new xjf(this) { // from class: sv7
                public final /* synthetic */ vv7 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b32 = b;
                    vv7 vv7Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                vv7Var.g2 = true;
                                m0f m0fVar = vv7Var.p2;
                                if (m0fVar != null) {
                                    m0fVar.run();
                                    break;
                                }
                            } else {
                                vv7Var.f2 = false;
                                vv7Var.b2.setLoading(false);
                                if (vv7Var.t2 != null && !c.P(str)) {
                                    vv7Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (vv7Var.g2) {
                                if (!bool.booleanValue()) {
                                    vv7Var.g2 = false;
                                    vv7Var.f2 = false;
                                    vv7Var.b2.setLoading(false);
                                    if (!vv7Var.c2.m) {
                                        xjf xjfVar2 = vv7Var.t2;
                                        if (xjfVar2 != null) {
                                            xjfVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        vv7Var.h2 = true;
                                        vv7Var.dismiss();
                                        xjf xjfVar3 = vv7Var.t2;
                                        if (xjfVar3 != null) {
                                            xjfVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!vv7Var.h2) {
                                        vv7Var.h2 = true;
                                        vv7Var.g2 = false;
                                        vv7Var.f2 = false;
                                        vv7Var.dismiss();
                                        Runnable runnable = vv7Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!vv7Var.i2) {
                                        vv7Var.i2 = true;
                                        Runnable runnable2 = vv7Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            xjf xjfVar4 = vv7Var.r2;
                            if (xjfVar4 != null) {
                                xjfVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            x55 x55Var2 = (x55) obj;
                            vv7Var.f2 = false;
                            vv7Var.b2.setLoading(false);
                            if (x55Var2 != null && !vv7Var.h2 && !vv7Var.L) {
                                vv7Var.c2 = x55Var2;
                                vv7Var.x2 = true;
                                vv7Var.W0();
                                vv7Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new rv7(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        ave aveVar = this.K0;
        String a0 = md6.a0(null, null, this.o2, c.t(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        String M0 = md6.M0(2131742409, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = a0;
        alertDialog$Builder.g(md6.M0(2131742407, null), null);
        alertDialog$Builder.j(md6.M0(2131742251, null), new xg((Object) context, i, (Object) aveVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void X0() {
        rv7 rv7Var = this.n2;
        pm.r(rv7Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        pm.i3(rv7Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, xjf xjfVar, xjf xjfVar2) {
        this.q2 = runnable;
        this.r2 = xjfVar;
        this.t2 = xjfVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(x55 x55Var) {
        this.c2 = x55Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = pm.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new hc6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(x55Var, new zu4((Object) this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        x76 x76Var = this.Y1;
        x76Var.setText(charSequence);
        x76Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void c1(CharSequence charSequence, String str) {
        this.V1.setText(str);
        setTitle(str);
        x76 x76Var = this.W1;
        x76Var.setText(charSequence);
        x76Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        if (this.g2 && !this.h2) {
            this.h2 = true;
            this.g2 = false;
            Runnable runnable = this.q2;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.j2 = false;
        pm.r(this.k2);
        pm.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override // ny0, sh0
    public final d41 j() {
        return new d41(this.v2, this.K0);
    }
}
