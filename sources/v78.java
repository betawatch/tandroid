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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v78 extends f01 {
    public static final /* synthetic */ int y2 = 0;
    public final c U1;
    public final TextView V1;
    public final nj6 W1;
    public final nld X1;
    public final nj6 Y1;
    public final TextView Z1;
    public final y71 a2;
    public final y71 b2;
    public oe5 c2;
    public Runnable d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final r78 k2;
    public int l2;
    public i07 m2;
    public final r78 n2;
    public int o2;
    public ktd p2;
    public Runnable q2;
    public ege r2;
    public Runnable s2;
    public ege t2;
    public final ImageView u2;
    public final FrameLayout v2;
    public ege w2;
    public boolean x2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [bqd, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public v78(Context context, int i, TL_stars.StarGift starGift, bqd bqdVar) {
        super(context, bqdVar);
        int i2;
        final ?? r12;
        ?? r13;
        Object obj;
        boolean z;
        final byte b = 0;
        this.k2 = new r78(this, (byte) 0);
        this.n2 = new r78(this, (byte) 2);
        this.o2 = 2131749476;
        this.a = i;
        this.U1 = c.F(i);
        D();
        this.R1.setLayoutParams(new co9(-1, -2));
        this.t1 = 0.1f;
        float f = this.v0 / an.p;
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1.addView(frameLayout, hyg.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.u2 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_close);
        hrd.s(imageView, fqd.g6, bqdVar, PorterDuff.Mode.SRC_IN);
        imageView.setBackground(fqd.d0(fqd.u0(fqd.c6, bqdVar), 1, -1));
        imageView.setContentDescription(oo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t78
            public final /* synthetic */ v78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                v78 v78Var = this.b;
                switch (b2) {
                    case 0:
                        v78Var.dismiss();
                        break;
                    case 1:
                        if (!v78Var.f2) {
                            v78Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!v78Var.f2 && !v78Var.j2 && v78Var.c2 != null) {
                            if (v78Var.d2 == null) {
                                v78Var.W0();
                                break;
                            } else {
                                v78Var.j2 = true;
                                v78Var.b2.setLoading(true);
                                an.i3(v78Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        imageView.setVisibility(8);
        frameLayout.addView(imageView, hyg.d(40, 40.0f, 51, f + 8.0f, 8.0f, 0.0f, 0.0f));
        if (starGift != null) {
            u78 u78Var = new u78(i, bqdVar, context);
            if (tfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class) != null) {
                obj = null;
                z = true;
            } else {
                obj = null;
                z = false;
            }
            r12 = 1;
            r13 = obj;
            i2 = 8;
            u78Var.h(starGift, false, false, false, z, false);
            u78Var.setImageSize(an.M(90.0f));
            u78Var.N.setVisibility(8);
            frameLayout.addView(u78Var, hyg.d(q28.E1, 120.0f, 49, 0.0f, 20.0f, 0.0f, 12.0f));
        } else {
            i2 = 8;
            r12 = 1;
            r13 = 0;
        }
        int i3 = fqd.A6;
        TextView b2 = q7h.b(context, 20.0f, i3, r12, r13);
        this.V1 = b2;
        b2.setGravity(17);
        this.R1.addView(b2, hyg.t(-1, -2, 17, 32, starGift == null ? 20 : 0, 32, 0));
        nj6 nj6Var = new nj6(context, bqdVar);
        this.W1 = nj6Var;
        nj6Var.setTextSize(r12, 15.0f);
        nj6Var.setGravity(17);
        hrd.X(nj6Var, i3, bqdVar);
        hrd.G(nj6Var, fqd.D6, bqdVar);
        this.R1.addView(nj6Var, hyg.t(-1, -2, 17, 32, 8, 32, 0));
        nld nldVar = new nld(context, bqdVar);
        this.X1 = nldVar;
        nldVar.n = 0.4f;
        nldVar.requestLayout();
        float f2 = f + 14.0f;
        this.R1.addView(nldVar, hyg.s(-1, -2, 7, f2, 18.0f, f2, 0.0f));
        nj6 nj6Var2 = new nj6(context, bqdVar);
        this.Y1 = nj6Var2;
        nj6Var2.setTextSize(r12, 15.0f);
        nj6Var2.setGravity(17);
        hrd.X(nj6Var2, i3, bqdVar);
        nj6Var2.setVisibility(i2);
        this.R1.addView(nj6Var2, hyg.t(-1, -2, 17, 32, 16, 32, 0));
        TextView b3 = q7h.b(context, 14.0f, fqd.s6, false, r13);
        this.Z1 = b3;
        b3.setGravity(17);
        this.R1.addView(b3, hyg.t(-1, -2, 17, 32, 14, 32, 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        hrd.h(fqd.b5, bqdVar, frameLayout2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        y71 y71Var = new y71(bqdVar, context, false);
        this.a2 = y71Var;
        y71Var.f();
        y71Var.setBackground(fqd.Z(an.M(24.0f), fqd.q1(0.07f, fqd.u0(i3, bqdVar))));
        y71Var.setTextColorKey(i3);
        y71Var.i(oo6.M0(2131752532, r13), false, r12);
        y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: t78
            public final /* synthetic */ v78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = r12;
                v78 v78Var = this.b;
                switch (b22) {
                    case 0:
                        v78Var.dismiss();
                        break;
                    case 1:
                        if (!v78Var.f2) {
                            v78Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!v78Var.f2 && !v78Var.j2 && v78Var.c2 != null) {
                            if (v78Var.d2 == null) {
                                v78Var.W0();
                                break;
                            } else {
                                v78Var.j2 = true;
                                v78Var.b2.setLoading(true);
                                an.i3(v78Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(y71Var, hyg.m(1.0f, 0, 48, 0, 6, 0));
        y71 y71Var2 = new y71(bqdVar, context, r12);
        this.b2 = y71Var2;
        y71Var2.f();
        y71Var2.i(oo6.M0(2131751740, r13), false, r12);
        final byte b4 = 2;
        y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: t78
            public final /* synthetic */ v78 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                v78 v78Var = this.b;
                switch (b22) {
                    case 0:
                        v78Var.dismiss();
                        break;
                    case 1:
                        if (!v78Var.f2) {
                            v78Var.dismiss();
                            break;
                        }
                        break;
                    default:
                        if (!v78Var.f2 && !v78Var.j2 && v78Var.c2 != null) {
                            if (v78Var.d2 == null) {
                                v78Var.W0();
                                break;
                            } else {
                                v78Var.j2 = true;
                                v78Var.b2.setLoading(true);
                                an.i3(v78Var.k2, 5000L);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(y71Var2, hyg.m(1.0f, 0, 48, 6, 0, 0));
        float f3 = f + 16.0f;
        frameLayout2.addView(linearLayout, hyg.d(-1, 48.0f, q28.D1, f3, 8.0f, f3, 16.0f));
        this.b.addView(frameLayout2, hyg.e(-1, -2, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.v2 = frameLayout3;
        frameLayout3.setPadding(an.M(6.0f) + this.v0, 0, an.M(6.0f) + this.v0, 0);
        this.b.addView(frameLayout3, hyg.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
        pn9 pn9Var = this.m1;
        pn9Var.setPadding(pn9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), an.M(72.0f) + this.m1.getPaddingBottom());
    }

    public static boolean U0(Context context, int i, bqd bqdVar, long j, int i2) {
        if (c.F(i).C() >= j) {
            return true;
        }
        String a0 = oo6.a0(null, null, i2, c.t(j, false));
        HashMap hashMap = w88.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        String M0 = oo6.M0(2131742508, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = a0;
        alertDialog$Builder.g(oo6.M0(2131742506, null), null);
        alertDialog$Builder.j(oo6.M0(2131742350, null), new wg((Object) context, i, (Object) bqdVar, (byte) 11));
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
        i07 i07Var = this.m2;
        if (i07Var != null) {
            i07Var.run();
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
        ege egeVar = this.w2;
        y71 y71Var = this.b2;
        final byte b = 1;
        if (egeVar != null && !this.x2) {
            this.f2 = true;
            y71Var.setLoading(true);
            final byte b2 = 2;
            this.w2.a(new ege(this) { // from class: s78
                public final /* synthetic */ v78 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b3 = b2;
                    v78 v78Var = this.b;
                    switch (b3) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                v78Var.g2 = true;
                                ktd ktdVar = v78Var.p2;
                                if (ktdVar != null) {
                                    ktdVar.run();
                                    break;
                                }
                            } else {
                                v78Var.f2 = false;
                                v78Var.b2.setLoading(false);
                                if (v78Var.t2 != null && !c.P(str)) {
                                    v78Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (v78Var.g2) {
                                if (!bool.booleanValue()) {
                                    v78Var.g2 = false;
                                    v78Var.f2 = false;
                                    v78Var.b2.setLoading(false);
                                    if (!v78Var.c2.m) {
                                        ege egeVar2 = v78Var.t2;
                                        if (egeVar2 != null) {
                                            egeVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        v78Var.h2 = true;
                                        v78Var.dismiss();
                                        ege egeVar3 = v78Var.t2;
                                        if (egeVar3 != null) {
                                            egeVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!v78Var.h2) {
                                        v78Var.h2 = true;
                                        v78Var.g2 = false;
                                        v78Var.f2 = false;
                                        v78Var.dismiss();
                                        Runnable runnable = v78Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!v78Var.i2) {
                                        v78Var.i2 = true;
                                        Runnable runnable2 = v78Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            ege egeVar4 = v78Var.r2;
                            if (egeVar4 != null) {
                                egeVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            oe5 oe5Var = (oe5) obj;
                            v78Var.f2 = false;
                            v78Var.b2.setLoading(false);
                            if (oe5Var != null && !v78Var.h2 && !v78Var.L) {
                                v78Var.c2 = oe5Var;
                                v78Var.x2 = true;
                                v78Var.W0();
                                v78Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            });
            return;
        }
        oe5 oe5Var = this.c2.f;
        c cVar = this.U1;
        long j = (oe5Var == null || !cVar.Q()) ? this.c2.b + this.e2 : this.c2.f.b;
        final byte b3 = 0;
        if (cVar.C() >= j) {
            this.f2 = true;
            y71Var.setLoading(true);
            cVar.w0(this.c2, new ege(this) { // from class: s78
                public final /* synthetic */ v78 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b32 = b3;
                    v78 v78Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                v78Var.g2 = true;
                                ktd ktdVar = v78Var.p2;
                                if (ktdVar != null) {
                                    ktdVar.run();
                                    break;
                                }
                            } else {
                                v78Var.f2 = false;
                                v78Var.b2.setLoading(false);
                                if (v78Var.t2 != null && !c.P(str)) {
                                    v78Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (v78Var.g2) {
                                if (!bool.booleanValue()) {
                                    v78Var.g2 = false;
                                    v78Var.f2 = false;
                                    v78Var.b2.setLoading(false);
                                    if (!v78Var.c2.m) {
                                        ege egeVar2 = v78Var.t2;
                                        if (egeVar2 != null) {
                                            egeVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        v78Var.h2 = true;
                                        v78Var.dismiss();
                                        ege egeVar3 = v78Var.t2;
                                        if (egeVar3 != null) {
                                            egeVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!v78Var.h2) {
                                        v78Var.h2 = true;
                                        v78Var.g2 = false;
                                        v78Var.f2 = false;
                                        v78Var.dismiss();
                                        Runnable runnable = v78Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!v78Var.i2) {
                                        v78Var.i2 = true;
                                        Runnable runnable2 = v78Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            ege egeVar4 = v78Var.r2;
                            if (egeVar4 != null) {
                                egeVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            oe5 oe5Var2 = (oe5) obj;
                            v78Var.f2 = false;
                            v78Var.b2.setLoading(false);
                            if (oe5Var2 != null && !v78Var.h2 && !v78Var.L) {
                                v78Var.c2 = oe5Var2;
                                v78Var.x2 = true;
                                v78Var.W0();
                                v78Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new ege(this) { // from class: s78
                public final /* synthetic */ v78 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b32 = b;
                    v78 v78Var = this.b;
                    switch (b32) {
                        case 0:
                            String str = (String) obj;
                            if (str == null) {
                                v78Var.g2 = true;
                                ktd ktdVar = v78Var.p2;
                                if (ktdVar != null) {
                                    ktdVar.run();
                                    break;
                                }
                            } else {
                                v78Var.f2 = false;
                                v78Var.b2.setLoading(false);
                                if (v78Var.t2 != null && !c.P(str)) {
                                    v78Var.t2.a(str);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            Boolean bool = (Boolean) obj;
                            if (v78Var.g2) {
                                if (!bool.booleanValue()) {
                                    v78Var.g2 = false;
                                    v78Var.f2 = false;
                                    v78Var.b2.setLoading(false);
                                    if (!v78Var.c2.m) {
                                        ege egeVar2 = v78Var.t2;
                                        if (egeVar2 != null) {
                                            egeVar2.a("WALLET_SEND_FAILED");
                                            break;
                                        }
                                    } else {
                                        v78Var.h2 = true;
                                        v78Var.dismiss();
                                        ege egeVar3 = v78Var.t2;
                                        if (egeVar3 != null) {
                                            egeVar3.a("WALLET_SEND_UNCERTAIN");
                                            break;
                                        }
                                    }
                                } else {
                                    if (!v78Var.h2) {
                                        v78Var.h2 = true;
                                        v78Var.g2 = false;
                                        v78Var.f2 = false;
                                        v78Var.dismiss();
                                        Runnable runnable = v78Var.q2;
                                        if (runnable != null) {
                                            runnable.run();
                                        }
                                    }
                                    if (!v78Var.i2) {
                                        v78Var.i2 = true;
                                        Runnable runnable2 = v78Var.s2;
                                        if (runnable2 != null) {
                                            runnable2.run();
                                        }
                                    }
                                }
                            }
                            ege egeVar4 = v78Var.r2;
                            if (egeVar4 != null) {
                                egeVar4.a(bool);
                                break;
                            }
                            break;
                        default:
                            oe5 oe5Var2 = (oe5) obj;
                            v78Var.f2 = false;
                            v78Var.b2.setLoading(false);
                            if (oe5Var2 != null && !v78Var.h2 && !v78Var.L) {
                                v78Var.c2 = oe5Var2;
                                v78Var.x2 = true;
                                v78Var.W0();
                                v78Var.x2 = false;
                                break;
                            }
                            break;
                    }
                }
            }, new r78(this, (byte) 1));
            return;
        }
        Context context = getContext();
        int i = this.a;
        bqd bqdVar = this.K0;
        String a0 = oo6.a0(null, null, this.o2, c.t(j, false));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        String M0 = oo6.M0(2131742508, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = a0;
        alertDialog$Builder.g(oo6.M0(2131742506, null), null);
        alertDialog$Builder.j(oo6.M0(2131742350, null), new wg((Object) context, i, (Object) bqdVar, (byte) 11));
        alertDialog$Builder.o();
    }

    public final void X0() {
        r78 r78Var = this.n2;
        an.r(r78Var);
        int i = this.l2;
        if (i <= 0) {
            return;
        }
        an.i3(r78Var, Math.max(0L, (i - ConnectionsManager.getInstance(this.a).getCurrentTime()) * 1000));
    }

    public final void Y0(Runnable runnable, ege egeVar, ege egeVar2) {
        this.q2 = runnable;
        this.r2 = egeVar;
        this.t2 = egeVar2;
    }

    public final void Z0(String str) {
        this.b2.i(str, false, true);
    }

    public final void a1(oe5 oe5Var) {
        this.c2 = oe5Var;
        Runnable runnable = this.d2;
        if (runnable != null) {
            runnable.run();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
        int M = an.M(140.0f);
        TextView textView = this.Z1;
        spannableStringBuilder.setSpan(new xn6(M, textView), 0, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        this.e2 = 0L;
        this.d2 = this.U1.m(oe5Var, new i35((Object) this, (byte) 24));
    }

    public final void b1(CharSequence charSequence) {
        nj6 nj6Var = this.Y1;
        nj6Var.setText(charSequence);
        nj6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void c1(CharSequence charSequence, String str) {
        this.V1.setText(str);
        setTitle(str);
        nj6 nj6Var = this.W1;
        nj6Var.setText(charSequence);
        nj6Var.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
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
        an.r(this.k2);
        an.r(this.n2);
        Runnable runnable2 = this.d2;
        if (runnable2 != null) {
            runnable2.run();
            this.d2 = null;
        }
        super.dismiss();
    }

    @Override // d01, si0
    public final w51 j() {
        return new w51(this.v2, this.K0);
    }
}
