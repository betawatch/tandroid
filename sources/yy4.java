// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class yy4 extends qb9 {
    public final wue c;
    public boolean d;
    public e e;
    public bqd f;
    public String h;
    public jy0 n;

    public yy4(wue wueVar) {
        this.c = wueVar;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // vb9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i != 3) {
            return i != 4 ? 5 : 4;
        }
        return 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        String G;
        ope opeVar;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            wi5 wi5Var = (wi5) view;
            if (this.d) {
                wi5Var.c.setText(rf6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                wi5Var.d.setText(pm.X2(rf6.a0("BoostingLinkAllows", null, 2131753298, new Object[0])));
            } else {
                wi5Var.c.setText(rf6.a0("BoostingUsedGiftLink", null, 2131753128, new Object[0]));
                wi5Var.d.setText(pm.X2(rf6.a0("BoostingLinkUsed", null, 2131753294, new Object[0])));
            }
            bqd bqdVar = this.f;
            if (bqdVar.boost != null) {
                long j = bqdVar.to_id;
                final ol3 ol3Var = new ol3(this, (byte) 11);
                wi5Var.c.setText(rf6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                SpannableStringBuilder X2 = pm.X2(rf6.M0(2131753296, null));
                final s8d b2 = gg7.w1(zhf.w0).b2(Long.valueOf(j));
                final byte b3 = 0;
                wi5Var.d.setText(pm.L2(X2, pm.S2("**" + iif.r(b2) + "**", ave.Rc, 2, new Runnable() { // from class: ti5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        s8d s8dVar = b2;
                        ol3 ol3Var2 = ol3Var;
                        switch (b4) {
                            case 0:
                                ol3Var2.a(s8dVar);
                                break;
                            default:
                                ol3Var2.a(s8dVar);
                                break;
                        }
                    }
                }, wi5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                wi5Var.c.setText(rf6.a0("BoostingGiftLink", null, 2131753455, new Object[0]));
                wi5Var.d.setText(pm.X2(rf6.a0("BoostingLinkAllowsAnyone", null, 2131753297, new Object[0])));
                return;
            }
            return;
        }
        byte b4 = 1;
        if (i2 == 1) {
            y86 y86Var = (y86) view;
            y86Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                y86Var.a(new wy4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                y86Var.a(new wy4(this, (byte) 0));
                return;
            }
            return;
        }
        byte b5 = 26;
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    p8 p8Var = (p8) view;
                    p8Var.setOkStyle(this.d);
                    p8Var.setOnClickListener(new ug3(this, p8Var, (byte) 19));
                    bqd bqdVar2 = this.f;
                    if (bqdVar2.boost != null || bqdVar2.flags == -1) {
                        p8Var.e = false;
                        k61 k61Var = p8Var.a;
                        k61Var.setShowZero(false);
                        k61Var.setEnabled(true);
                        k61Var.i(rf6.a0("Close", null, 2131751964, new Object[0]), false, true);
                        p8Var.setOnClickListener(new dg3(this, b5));
                        return;
                    }
                    return;
                }
                return;
            }
            gse gseVar = (gse) view;
            gseVar.setTextGravity(17);
            bwe.X(gseVar.getTextView(), ave.A6, null);
            gseVar.setTopPadding(14);
            gseVar.setBottomPadding(15);
            bqd bqdVar3 = this.f;
            if (bqdVar3.boost == null) {
                if (this.d) {
                    gseVar.setText(pm.S2(bqdVar3.to_id == -1 ? rf6.M0(2131753226, null) : rf6.M0(2131753225, null), ave.Rc, 0, new wy4(this, b4), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    gseVar.setText(rf6.a0("BoostingUsedLinkDate", null, 2131753127, rf6.a0("formatDateAtTime", null, 2131742092, rf6.D0().B0().format(date), rf6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                gseVar.setText(rf6.M0(2131753295, null));
                return;
            } else {
                gseVar.setFixedSize(14);
                gseVar.setText(null);
                return;
            }
        }
        ope opeVar2 = (ope) view;
        final bqd bqdVar4 = this.f;
        final ol3 ol3Var2 = new ol3(this, (byte) 11);
        wf0 wf0Var = opeVar2.h;
        FrameLayout frameLayout = opeVar2.x;
        wf0 wf0Var2 = opeVar2.f;
        TextView textView = opeVar2.a;
        TextView textView2 = opeVar2.b;
        wue wueVar = opeVar2.n;
        Date date2 = new Date(bqdVar4.date * 1000);
        opeVar2.e.setText(rf6.a0("formatDateAtTime", null, 2131742092, rf6.D0().B0().format(date2), rf6.D0().o0().format(date2)));
        TextView textView3 = opeVar2.d;
        bwe.X(textView3, bqdVar4.via_giveaway ? ave.g5 : ave.d5, wueVar);
        iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-nth.n(bqdVar4.from_id)));
        boolean V = gd2.V(O0);
        if (bqdVar4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) rf6.M0(2131753447, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(pm.S2(spannableStringBuilder.toString(), ave.Rc, 0, new Runnable() { // from class: jpe
                @Override // java.lang.Runnable
                public final void run() {
                    byte b6 = b;
                    bqd bqdVar5 = bqdVar4;
                    ol3 ol3Var3 = ol3Var2;
                    switch (b6) {
                        case 0:
                            ol3Var3.a(bqdVar5);
                            break;
                        default:
                            ol3Var3.a(bqdVar5);
                            break;
                    }
                }
            }, wueVar));
            textView3.setOnClickListener(new su8(ol3Var2, bqdVar4, (byte) 29));
        } else {
            textView3.setText(rf6.M0(V ? 2131753120 : 2131753119, null));
            textView3.setOnClickListener(null);
        }
        int i3 = bqdVar4.months;
        if (i3 == 12) {
            z = false;
            G = rf6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = rf6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = opeVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(rf6.a0("BoostingTelegramPremiumFor", null, 2131753135, objArr));
        if (O0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) O0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(wx3.m(pm.S2(spannableStringBuilder2.toString(), ave.Rc, 0, new q8b(ol3Var2, O0, (byte) 26), wueVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            wf0Var2.g(O0, new nd0(O0));
            frameLayout.setOnClickListener(new kpe(ol3Var2, O0, (byte) 0));
        } else {
            final s8d b22 = gg7.w1(zhf.w0).b2(Long.valueOf(bqdVar4.from_id.user_id));
            final byte b6 = 0;
            textView.setText(wx3.m(iif.k(b22, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            wf0Var2.g(b22, new nd0(0, b22));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: lpe
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b7 = b6;
                    s8d s8dVar = b22;
                    ol3 ol3Var3 = ol3Var2;
                    switch (b7) {
                        case 0:
                            ol3Var3.a(s8dVar);
                            break;
                        default:
                            ol3Var3.a(s8dVar);
                            break;
                    }
                }
            });
        }
        if (bqdVar4.to_id == -1 && bqdVar4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) rf6.M0(2131753300, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b7 = 1;
            textView3.setText(pm.S2(spannableStringBuilder3.toString(), ave.Rc, 0, new Runnable() { // from class: jpe
                @Override // java.lang.Runnable
                public final void run() {
                    byte b62 = b7;
                    bqd bqdVar5 = bqdVar4;
                    ol3 ol3Var3 = ol3Var2;
                    switch (b62) {
                        case 0:
                            ol3Var3.a(bqdVar5);
                            break;
                        default:
                            ol3Var3.a(bqdVar5);
                            break;
                    }
                }
            }, wueVar));
            textView2.setText(rf6.M0(2131753290, null));
            bwe.X(textView2, ave.d5, wueVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            wf0Var.setVisibility(8);
        } else {
            final s8d b23 = gg7.w1(zhf.w0).b2(Long.valueOf(bqdVar4.to_id));
            if (b23 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b8 = 1;
                spannableStringBuilder4.append((CharSequence) iif.k(b23, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(wx3.m(pm.S2(spannableStringBuilder4.toString(), ave.Rc, 0, new Runnable() { // from class: ti5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b8;
                        s8d s8dVar = b23;
                        ol3 ol3Var22 = ol3Var2;
                        switch (b42) {
                            case 0:
                                ol3Var22.a(s8dVar);
                                break;
                            default:
                                ol3Var22.a(s8dVar);
                                break;
                        }
                    }
                }, wueVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                wf0Var.g(b23, new nd0(0, b23));
                opeVar = opeVar2;
                opeVar.y.setOnClickListener(new View.OnClickListener() { // from class: lpe
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b8;
                        s8d s8dVar = b23;
                        ol3 ol3Var3 = ol3Var2;
                        switch (b72) {
                            case 0:
                                ol3Var3.a(s8dVar);
                                break;
                            default:
                                ol3Var3.a(s8dVar);
                                break;
                        }
                    }
                });
                if (bqdVar4.boost == null) {
                    opeVar.H.setVisibility(8);
                    return;
                }
                return;
            }
        }
        opeVar = opeVar2;
        if (bqdVar4.boost == null) {
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View y86Var;
        Context context = viewGroup.getContext();
        wue wueVar = this.c;
        if (i == 1) {
            y86Var = new y86(context, wueVar);
        } else if (i == 2) {
            y86Var = new ope(context, wueVar);
        } else if (i == 3) {
            y86Var = new gse(context, wueVar);
        } else if (i != 4) {
            y86Var = i != 5 ? new wi5(context, wueVar) : new View(context);
        } else {
            y86Var = new p8(context, wueVar);
            y86Var.setPadding(0, 0, 0, pm.M(14.0f));
        }
        return zo6.j(y86Var, y86Var, -1, -2);
    }
}
