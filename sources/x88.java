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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x88 extends l01 {
    public static final /* synthetic */ int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final vj6 W1;
    public final r3c X1;
    public final vj6 Y1;
    public final TextView Z1;
    public final f81 a2;
    public final f81 b2;
    public we5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final t88 k2;
    public int l2;
    public hz6 m2;
    public final t88 n2;
    public int o2;
    public fec p2;
    public Runnable q2;
    public kyc r2;
    public Runnable s2;
    public kyc t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public kyc w2;
    public boolean x2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [h8c, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public x88(Context context, int i, TL_stars.StarGift starGift, h8c h8cVar) {
        super(context, h8cVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.k2 = new t88(this, (byte) 0);
        this.n2 = new t88(this, (byte) 2);
        this.o2 = 2131749473;
        this.a = i;
        this.U1 = c.F(i);
        E();
        this.R1.setLayoutParams(new hp9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / cn.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, mgf.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        n9c.s(imageView, l8c.g6, h8cVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(l8c.d0(l8c.u0(l8c.c6, h8cVar), 1, -1));
        imageView.setContentDescription(xo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: v88
            public final /* synthetic */ x88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                x88 x88Var = this.b;
                switch (b2) {
                    case 0:
                        x88Var.dismiss();
                        break;
                    case 1:
                        if (!x88Var.f2) {
                            x88Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!x88Var.f2 && !x88Var.j2 && x88Var.c2 != null) {
                            if (x88Var.d2 == null) {
                                x88Var.W0();
                                break;
                            } else {
                                x88Var.j2 = true;
                                x88Var.b2.setLoading(true);
                                cn.h3(x88Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, mgf.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            w88 w88Var = new w88(i, h8cVar, context);
            if (ygb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            w88Var.h(starGift, false, false, false, z, false);
            w88Var.setImageSize(cn.M(90.0f));
            w88Var.N.setVisibility(8);
            frameLayout.addView(w88Var, mgf.d(j38.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = l8c.A6;
        TextView b2 = lpf.b(context, 20.0f, i3, r12, r13);
        this.V1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, mgf.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        vj6 vj6Var = new vj6(context, h8cVar);
        this.W1 = vj6Var;
        vj6Var.setTextSize(r12, 15.0f);
        vj6Var.setGravity(17);
        n9c.X(vj6Var, i3, h8cVar);
        n9c.G(vj6Var, l8c.D6, h8cVar);
        this.R1.addView(vj6Var, mgf.t(-1, -2, 17, 32, 8, 32, 0));
        r3c r3cVar = new r3c(context, h8cVar);
        this.X1 = r3cVar;
        float f2 = f + 14.0f;
        this.R1.addView(r3cVar, mgf.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        vj6 vj6Var2 = new vj6(context, h8cVar);
        this.Y1 = vj6Var2;
        vj6Var2.setTextSize(r12, 15.0f);
        vj6Var2.setGravity(17);
        n9c.X(vj6Var2, i3, h8cVar);
        vj6Var2.setVisibility(i2);
        this.R1.addView(vj6Var2, mgf.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = lpf.b(context, 14.0f, l8c.s6, false, r13);
        this.Z1 = b3;
        b3.setGravity(17);
        this.R1.addView(b3, mgf.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        n9c.h(l8c.b5, h8cVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        f81 f81Var = new f81(h8cVar, context, false);
        this.a2 = f81Var;
        f81Var.f();
        f81Var.setBackground(l8c.Z(cn.M(24.0f), l8c.q1(0.07f, l8c.u0(i3, h8cVar))));
        f81Var.setTextColorKey(i3);
        f81Var.i(xo6.M0(2131752532, r13), false, r12);
        f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: v88
            public final /* synthetic */ x88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                x88 x88Var = this.b;
                switch (b22) {
                    case 0:
                        x88Var.dismiss();
                        break;
                    case 1:
                        if (!x88Var.f2) {
                            x88Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!x88Var.f2 && !x88Var.j2 && x88Var.c2 != null) {
                            if (x88Var.d2 == null) {
                                x88Var.W0();
                                break;
                            } else {
                                x88Var.j2 = true;
                                x88Var.b2.setLoading(true);
                                cn.h3(x88Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(f81Var, mgf.m(1.0f, 0, 48, 0, 6, 0));
        f81 f81Var2 = new f81(h8cVar, context, r12);
        this.b2 = f81Var2;
        f81Var2.f();
        f81Var2.i(xo6.M0(2131751740, r13), false, r12);
        final byte b4 = 2;
        f81Var2.setOnClickListener(new View.OnClickListener(this) { // from class: v88
            public final /* synthetic */ x88 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                x88 x88Var = this.b;
                switch (b22) {
                    case 0:
                        x88Var.dismiss();
                        break;
                    case 1:
                        if (!x88Var.f2) {
                            x88Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!x88Var.f2 && !x88Var.j2 && x88Var.c2 != null) {
                            if (x88Var.d2 == null) {
                                x88Var.W0();
                                break;
                            } else {
                                x88Var.j2 = true;
                                x88Var.b2.setLoading(true);
                                cn.h3(x88Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(f81Var2, mgf.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, mgf.d(-1, 48.0f, j38.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, mgf.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, mgf.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        uo9 uo9Var = this.m1;
        uo9Var.setPadding(uo9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), cn.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, h8c h8cVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = xo6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = z98.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131742505, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = a0;
        alertDialog$Builder.g(xo6.M0(2131742503, null), null);
        alertDialog$Builder.j(xo6.M0(2131742347, null), new xg((Object) context, i, (Object) h8cVar, (byte) 11));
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
        hz6 hz6Var = this.m2;
        if (hz6Var != null) {
            hz6Var.run();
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
        kyc kycVar = this.w2;
        f81 f81Var = this.b2;
        final byte b = 1;
        if (kycVar != null && !this.x2) {
            this.f2 = true;
            f81Var.setLoading(true);
            final byte b2 = 2;
            this.w2.a(new kyc(this) { // from class: u88
                public final /* synthetic */ x88 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b3 = b2;
                    x88 x88Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                x88Var.g2 = true;
                                fec fecVar = x88Var.p2;
                                if (fecVar != null) {
                                    fecVar.run();
                                    break;
                                }
                            } else {
                                x88Var.f2 = false;
                                x88Var.b2.setLoading(false);
                                if (x88Var.t2 != null && !c.P(str)) {
                                    x88Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (x88Var.g2) {
                                if (!bool.booleanValue()) {
                                    x88Var.g2 = false;
                                    x88Var.f2 = false;
                                    x88Var.b2.setLoading(false);
                                    if (!x88Var.c2.m) {
                                        kyc kycVar2 = x88Var.t2;
                                        if (kycVar2 != null) {
                                            kycVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        x88Var.h2 = true;
                                        x88Var.dismiss();
                                        kyc kycVar3 = x88Var.t2;
                                        if (kycVar3 != null) {
                                            kycVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!x88Var.h2) {
                                        x88Var.h2 = true;
                                        x88Var.g2 = false;
                                        x88Var.f2 = false;
                                        x88Var.dismiss();
                                        Runnable runnable = x88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!x88Var.i2) {
                                        x88Var.i2 = true;
                                        Runnable runnable2 = x88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            kyc kycVar4 = x88Var.r2;
                            if (kycVar4 != null) {
                                kycVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            we5 we5Var = (we5) obj;
                            x88Var.f2 = false;
                            x88Var.b2.setLoading(false);
                            if (we5Var != null && !x88Var.h2 && !x88Var.L) {
                                x88Var.c2 = we5Var;
                                x88Var.x2 = true;
                                x88Var.W0();
                                x88Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        we5 we5Var = this.c2.f;
        c cVar = this.U1;
        long j = (we5Var == null || !cVar.Q()) ? this.c2.b + this.e2 : this.c2.f.b;
        final byte b3 = 0;
        if (cVar.C() >= j) {
            this.f2 = true;
            f81Var.setLoading(true);
            cVar.w0(this.c2, new kyc(this) { // from class: u88
                public final /* synthetic */ x88 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b32 = b3;
                    x88 x88Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                x88Var.g2 = true;
                                fec fecVar = x88Var.p2;
                                if (fecVar != null) {
                                    fecVar.run();
                                    break;
                                }
                            } else {
                                x88Var.f2 = false;
                                x88Var.b2.setLoading(false);
                                if (x88Var.t2 != null && !c.P(str)) {
                                    x88Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (x88Var.g2) {
                                if (!bool.booleanValue()) {
                                    x88Var.g2 = false;
                                    x88Var.f2 = false;
                                    x88Var.b2.setLoading(false);
                                    if (!x88Var.c2.m) {
                                        kyc kycVar2 = x88Var.t2;
                                        if (kycVar2 != null) {
                                            kycVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        x88Var.h2 = true;
                                        x88Var.dismiss();
                                        kyc kycVar3 = x88Var.t2;
                                        if (kycVar3 != null) {
                                            kycVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!x88Var.h2) {
                                        x88Var.h2 = true;
                                        x88Var.g2 = false;
                                        x88Var.f2 = false;
                                        x88Var.dismiss();
                                        Runnable runnable = x88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!x88Var.i2) {
                                        x88Var.i2 = true;
                                        Runnable runnable2 = x88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            kyc kycVar4 = x88Var.r2;
                            if (kycVar4 != null) {
                                kycVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            we5 we5Var2 = (we5) obj;
                            x88Var.f2 = false;
                            x88Var.b2.setLoading(false);
                            if (we5Var2 != null && !x88Var.h2 && !x88Var.L) {
                                x88Var.c2 = we5Var2;
                                x88Var.x2 = true;
                                x88Var.W0();
                                x88Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new kyc(this) { // from class: u88
                public final /* synthetic */ x88 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b32 = b;
                    x88 x88Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                x88Var.g2 = true;
                                fec fecVar = x88Var.p2;
                                if (fecVar != null) {
                                    fecVar.run();
                                    break;
                                }
                            } else {
                                x88Var.f2 = false;
                                x88Var.b2.setLoading(false);
                                if (x88Var.t2 != null && !c.P(str)) {
                                    x88Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (x88Var.g2) {
                                if (!bool.booleanValue()) {
                                    x88Var.g2 = false;
                                    x88Var.f2 = false;
                                    x88Var.b2.setLoading(false);
                                    if (!x88Var.c2.m) {
                                        kyc kycVar2 = x88Var.t2;
                                        if (kycVar2 != null) {
                                            kycVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        x88Var.h2 = true;
                                        x88Var.dismiss();
                                        kyc kycVar3 = x88Var.t2;
                                        if (kycVar3 != null) {
                                            kycVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!x88Var.h2) {
                                        x88Var.h2 = true;
                                        x88Var.g2 = false;
                                        x88Var.f2 = false;
                                        x88Var.dismiss();
                                        Runnable runnable = x88Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!x88Var.i2) {
                                        x88Var.i2 = true;
                                        Runnable runnable2 = x88Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            kyc kycVar4 = x88Var.r2;
                            if (kycVar4 != null) {
                                kycVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            we5 we5Var2 = (we5) obj;
                            x88Var.f2 = false;
                            x88Var.b2.setLoading(false);
                            if (we5Var2 != null && !x88Var.h2 && !x88Var.L) {
                                x88Var.c2 = we5Var2;
                                x88Var.x2 = true;
                                x88Var.W0();
                                x88Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new t88(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        h8c h8cVar = this.K0;
        String a0 = xo6.a0(null, null, this.o2, c.t(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131742505, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = a0;
        alertDialog$Builder.g(xo6.M0(2131742503, null), null);
        alertDialog$Builder.j(xo6.M0(2131742347, null), new xg((Object) context, i, (Object) h8cVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void X0() {
        t88 t88Var = this.n2;
        cn.r(t88Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        cn.h3(t88Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, kyc kycVar, kyc kycVar2) {
        this.q2 = runnable;
        this.r2 = kycVar;
        this.t2 = kycVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(we5 we5Var) {
        this.c2 = we5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = cn.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new go6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(we5Var, new o35((Object) this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        vj6 vj6Var = this.Y1;
        vj6Var.setText(charSequence);
        vj6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void c1(CharSequence charSequence, String str) {
        this.V1.setText(str);
        setTitle(str);
        vj6 vj6Var = this.W1;
        vj6Var.setText(charSequence);
        vj6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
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
        cn.r(this.k2);
        cn.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override // i01, vi0
    public final d61 j() {
        return new d61(this.v2, this.K0);
    }
}
