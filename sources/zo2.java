// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class zo2 extends dp2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ fp2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo2(fp2 fp2Var, Context context, byte b) {
        super(fp2Var, context);
        this.h = b;
        byte b2 = 5;
        final byte b3 = 0;
        byte b4 = 3;
        switch (b) {
            case 1:
                this.n = fp2Var;
                super(fp2Var, context);
                pgf pgfVar = new pgf(context, fp2Var.a, 0, false, new uo2(fp2Var, b2), new vo2(fp2Var, b2), null, fp2Var.K0);
                this.d = pgfVar;
                pgfVar.z1();
                pgf pgfVar2 = this.d;
                pgfVar2.j3.r = false;
                pgfVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pm.M(60.0f) + pm.n);
                this.d.l(new qo2(this, b4));
                this.c.addView(this.d, 0, g2i.c(-1.0f, -1));
                a aVar = new a(context, fp2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i = ave.A6;
                bwe.l(aVar2, 5, i, fp2Var.K0);
                bwe.l(this.a, 3, ave.t8, fp2Var.K0);
                this.a.setBackButtonImage(R.drawable.ic_ab_back);
                bwe.l(this.a, 1, ave.s8, fp2Var.K0);
                this.a.setTitle(rf6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-pm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new tg2(this, (byte) 6));
                this.c.addView(this.a, g2i.e(-1, 56, 48));
                LinearLayout j = dd8.j(context, 0);
                j.setPadding(pm.M(7.0f), 0, pm.M(7.0f), pm.M(12.0f));
                k61 k61Var = new k61(fp2Var.K0, context, true);
                k61Var.e();
                int i2 = ave.X5;
                k61Var.setColor(en2.f(0.125f, ave.u0(i2, fp2Var.K0), ave.u0(i, fp2Var.K0)));
                k61Var.setText(rf6.M0(2131751823, null));
                k61Var.f();
                if (k61Var.getBackground() != null) {
                    Drawable background = k61Var.getBackground();
                    wue wueVar = fp2Var.K0;
                    k61Var.setBackground(background);
                    wve o = bwe.o(k61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        vve vveVar = new vve();
                        o.e = vveVar;
                        vveVar.c(i2, i, 3, 0.125f, wueVar);
                        vveVar.g = bwe.t(background);
                    }
                }
                k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: ep2
                    public final /* synthetic */ zo2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b3;
                        zo2 zo2Var = this.b;
                        switch (b5) {
                            case 0:
                                zo2Var.n.F1.f(false, true);
                                break;
                            default:
                                zo2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(k61Var, g2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                final byte b5 = 1;
                k61 k61Var2 = new k61(fp2Var.K0, context, true);
                k61Var2.setText(rf6.M0(2131751825, null));
                k61Var2.f();
                k61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ep2
                    public final /* synthetic */ zo2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b5;
                        zo2 zo2Var = this.b;
                        switch (b52) {
                            case 0:
                                zo2Var.n.F1.f(false, true);
                                break;
                            default:
                                zo2Var.n.F1.f(true, true);
                                break;
                        }
                    }
                });
                j.addView(k61Var2, g2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, g2i.f(-2.0f, -1, 80, 0, 0, 0, pm.n));
                a();
                break;
            default:
                this.n = fp2Var;
                pm.F2(this.b);
                pgf pgfVar3 = new pgf(context, fp2Var.a, 0, false, new uo2(fp2Var, b4), new vo2(fp2Var, (byte) 2), null, fp2Var.K0);
                this.d = pgfVar3;
                pgfVar3.z1();
                pgf pgfVar4 = this.d;
                pgfVar4.j3.r = false;
                pgfVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pm.M(60.0f) + pm.n);
                this.c.addView(fp2Var.z1, g2i.g());
                this.c.addView(this.d, 0, g2i.c(-1.0f, -1));
                this.c.addView(fp2Var.B1, g2i.g());
                a aVar3 = new a(context, fp2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                bwe.l(this.a, 5, ave.A6, fp2Var.K0);
                bwe.l(this.a, 3, ave.t8, fp2Var.K0);
                a aVar4 = this.a;
                boolean z = fp2Var.G1;
                aVar4.setBackButtonImage(z ? R.drawable.ic_ab_close : R.drawable.ic_ab_back);
                bwe.l(this.a, 1, ave.s8, fp2Var.K0);
                this.a.setTitle(rf6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-pm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new tg2(this, (byte) 4));
                this.c.addView(this.a, g2i.e(-1, 56, 48));
                this.c.addView(fp2Var.x1, g2i.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                t6 y = this.a.y();
                y.setGlassMode(true);
                y.setTranslationX(-pm.M(7.0f));
                y.a(3, R.drawable.outline_header_search);
                k61 k61Var3 = new k61(fp2Var.K0, getContext(), true);
                fp2Var.r1 = k61Var3;
                k61Var3.f();
                fp2Var.r1.setText(rf6.M0(2131747363, null));
                fp2Var.r1.setOnClickListener(new d81(this, (byte) 21));
                if (z) {
                    fp2Var.r1.setVisibility(8);
                }
                this.c.addView(fp2Var.r1, g2i.f(48.0f, -1, 80, pm.M(12.0f), 0, pm.M(12.0f), pm.M(12.0f) + pm.n));
                a();
                break;
        }
    }

    @Override // dp2
    public final float b() {
        switch (this.h) {
            case 0:
                return qwh.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override // dp2
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.x1.setTranslationY(Math.max(pm.M(8.0f) + pm.m, b() + pm.M(4.0f)));
                break;
            default:
                super.c();
                break;
        }
    }
}
