// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class zy4 extends kc9 {
    public final rtb c;
    public boolean d;
    public e e;
    public TLRPC.TL_payments_checkedGiftCode f;
    public String h;
    public by0 n;

    public zy4(rtb rtbVar) {
        this.c = rtbVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    public abstract void E();

    public abstract void F(TLObject tLObject);

    @Override // rc9
    public final int b() {
        return 5;
    }

    @Override // rc9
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        boolean z;
        String G;
        dob dobVar;
        int i2 = od9Var.f;
        View view = od9Var.a;
        final byte b = 0;
        if (i2 == 0) {
            ej5 ej5Var = (ej5) view;
            if (this.d) {
                ej5Var.c.setText(of6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                ej5Var.d.setText(ol.T2(of6.a0("BoostingLinkAllows", null, 2131753328, new Object[0])));
            } else {
                ej5Var.c.setText(of6.a0("BoostingUsedGiftLink", null, 2131753158, new Object[0]));
                ej5Var.d.setText(ol.T2(of6.a0("BoostingLinkUsed", null, 2131753324, new Object[0])));
            }
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = this.f;
            if (tL_payments_checkedGiftCode.boost != null) {
                long j = tL_payments_checkedGiftCode.to_id;
                final wl3 wl3Var = new wl3(this, (byte) 11);
                ej5Var.c.setText(of6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                SpannableStringBuilder T2 = ol.T2(of6.M0(2131753326, null));
                final TLRPC.User X1 = yg7.s1(xgc.t0).X1(Long.valueOf(j));
                final byte b2 = 0;
                ej5Var.d.setText(ol.H2(T2, ol.O2("**" + lhc.r(X1) + "**", wtb.Xc, 2, new Runnable() { // from class: aj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user = X1;
                        wl3 wl3Var2 = wl3Var;
                        switch (b3) {
                            case 0:
                                wl3Var2.a(user);
                                break;
                            default:
                                wl3Var2.a(user);
                                break;
                        }
                    }
                }, ej5Var.e), "%1$s"));
            }
            if (this.f.to_id == -1) {
                ej5Var.c.setText(of6.a0("BoostingGiftLink", null, 2131753485, new Object[0]));
                ej5Var.d.setText(ol.T2(of6.a0("BoostingLinkAllowsAnyone", null, 2131753327, new Object[0])));
                return;
            }
            return;
        }
        byte b3 = 1;
        if (i2 == 1) {
            h96 h96Var = (h96) view;
            h96Var.setSlug(this.h);
            if (this.f.boost != null && this.h == null) {
                h96Var.a(new xy4(this, (byte) 0));
            }
            String str = this.h;
            if ((str == null || str.isEmpty()) && this.f.to_id == -1) {
                h96Var.a(new xy4(this, (byte) 0));
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    n8 n8Var = (n8) view;
                    n8Var.setOkStyle(this.d);
                    n8Var.setOnClickListener(new ig3(this, n8Var, (byte) 19));
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode2 = this.f;
                    if (tL_payments_checkedGiftCode2.boost != null || tL_payments_checkedGiftCode2.flags == -1) {
                        n8Var.e = false;
                        a61 a61Var = n8Var.a;
                        a61Var.setShowZero(false);
                        a61Var.setEnabled(true);
                        a61Var.i(of6.a0("Close", null, 2131751998, new Object[0]), false, true);
                        n8Var.setOnClickListener(new kj3(this, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            }
            erb erbVar = (erb) view;
            erbVar.setTextGravity(17);
            uub.X(erbVar.getTextView(), wtb.G6, null);
            erbVar.setTopPadding(14);
            erbVar.setBottomPadding(15);
            TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode3 = this.f;
            if (tL_payments_checkedGiftCode3.boost == null) {
                if (this.d) {
                    erbVar.setText(ol.O2(tL_payments_checkedGiftCode3.to_id == -1 ? of6.M0(2131753256, null) : of6.M0(2131753255, null), wtb.Xc, 0, new xy4(this, b3), this.c));
                    return;
                } else {
                    Date date = new Date(this.f.used_date * 1000);
                    erbVar.setText(of6.a0("BoostingUsedLinkDate", null, 2131753157, of6.a0("formatDateAtTime", null, 2131742327, of6.D0().B0().format(date), of6.D0().o0().format(date))));
                    return;
                }
            }
            String str2 = this.h;
            if (str2 == null || str2.isEmpty()) {
                erbVar.setText(of6.M0(2131753325, null));
                return;
            } else {
                erbVar.setFixedSize(14);
                erbVar.setText(null);
                return;
            }
        }
        dob dobVar2 = (dob) view;
        final TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode4 = this.f;
        final wl3 wl3Var2 = new wl3(this, (byte) 11);
        af0 af0Var = dobVar2.h;
        FrameLayout frameLayout = dobVar2.x;
        af0 af0Var2 = dobVar2.f;
        TextView textView = dobVar2.a;
        TextView textView2 = dobVar2.b;
        rtb rtbVar = dobVar2.n;
        Date date2 = new Date(tL_payments_checkedGiftCode4.date * 1000);
        dobVar2.e.setText(of6.a0("formatDateAtTime", null, 2131742327, of6.D0().B0().format(date2), of6.D0().o0().format(date2)));
        TextView textView3 = dobVar2.d;
        uub.X(textView3, tL_payments_checkedGiftCode4.via_giveaway ? wtb.m5 : wtb.j5, rtbVar);
        TLRPC.Chat M0 = yg7.s1(xgc.t0).M0(Long.valueOf(-uh3.n(tL_payments_checkedGiftCode4.from_id)));
        boolean V = ne2.V(M0);
        if (tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "**");
            spannableStringBuilder.append((CharSequence) of6.M0(2131753477, null));
            spannableStringBuilder.append((CharSequence) "**");
            textView3.setText(ol.O2(spannableStringBuilder.toString(), wtb.Xc, 0, new Runnable() { // from class: ynb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b4) {
                        case 0:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, rtbVar));
            textView3.setOnClickListener(new v29(wl3Var2, tL_payments_checkedGiftCode4, (byte) 29));
        } else {
            textView3.setText(of6.M0(V ? 2131753150 : 2131753149, null));
            textView3.setOnClickListener(null);
        }
        int i3 = tL_payments_checkedGiftCode4.months;
        if (i3 == 12) {
            z = false;
            G = of6.G(1, "Years", new Object[0]);
        } else {
            z = false;
            G = of6.G(i3, "Months", new Object[0]);
        }
        TextView textView4 = dobVar2.c;
        boolean z2 = z;
        Object[] objArr = new Object[1];
        objArr[z2 ? 1 : 0] = G;
        textView4.setText(of6.a0("BoostingTelegramPremiumFor", null, 2131753165, objArr));
        if (M0 != null) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "**");
            spannableStringBuilder2.append((CharSequence) M0.title);
            spannableStringBuilder2.append((CharSequence) "**");
            textView.setText(sx3.m(ol.O2(spannableStringBuilder2.toString(), wtb.Xc, 0, new heb((Object) wl3Var2, (Object) M0, (byte) 9), rtbVar), textView.getPaint().getFontMetricsInt(), false, null, 0));
            af0Var2.g(M0, new oc0(M0));
            frameLayout.setOnClickListener(new znb(wl3Var2, M0, (byte) 0));
        } else {
            final TLRPC.User X12 = yg7.s1(xgc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.from_id.user_id));
            final byte b4 = 0;
            textView.setText(sx3.m(lhc.k(X12, true), textView.getPaint().getFontMetricsInt(), false, null, 0));
            af0Var2.g(X12, new oc0(0, X12));
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: aob
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b4;
                    TLRPC.User user = X12;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b5) {
                        case 0:
                            wl3Var3.a(user);
                            break;
                        default:
                            wl3Var3.a(user);
                            break;
                    }
                }
            });
        }
        if (tL_payments_checkedGiftCode4.to_id == -1 && tL_payments_checkedGiftCode4.via_giveaway) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) "**");
            spannableStringBuilder3.append((CharSequence) of6.M0(2131753330, null));
            spannableStringBuilder3.append((CharSequence) "**");
            final byte b5 = 1;
            textView3.setText(ol.O2(spannableStringBuilder3.toString(), wtb.Xc, 0, new Runnable() { // from class: ynb
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode5 = tL_payments_checkedGiftCode4;
                    wl3 wl3Var3 = wl3Var2;
                    switch (b42) {
                        case 0:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                        default:
                            wl3Var3.a(tL_payments_checkedGiftCode5);
                            break;
                    }
                }
            }, rtbVar));
            textView2.setText(of6.M0(2131753320, null));
            uub.X(textView2, wtb.j5, rtbVar);
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).rightMargin = 0;
            af0Var.setVisibility(8);
        } else {
            final TLRPC.User X13 = yg7.s1(xgc.t0).X1(Long.valueOf(tL_payments_checkedGiftCode4.to_id));
            if (X13 != null) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                spannableStringBuilder4.append((CharSequence) "**");
                final byte b6 = 1;
                spannableStringBuilder4.append((CharSequence) lhc.k(X13, true));
                spannableStringBuilder4.append((CharSequence) "**");
                textView2.setText(sx3.m(ol.O2(spannableStringBuilder4.toString(), wtb.Xc, 0, new Runnable() { // from class: aj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        TLRPC.User user = X13;
                        wl3 wl3Var22 = wl3Var2;
                        switch (b32) {
                            case 0:
                                wl3Var22.a(user);
                                break;
                            default:
                                wl3Var22.a(user);
                                break;
                        }
                    }
                }, rtbVar), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                af0Var.g(X13, new oc0(0, X13));
                dobVar = dobVar2;
                dobVar.y.setOnClickListener(new View.OnClickListener() { // from class: aob
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b52 = b6;
                        TLRPC.User user = X13;
                        wl3 wl3Var3 = wl3Var2;
                        switch (b52) {
                            case 0:
                                wl3Var3.a(user);
                                break;
                            default:
                                wl3Var3.a(user);
                                break;
                        }
                    }
                });
                if (tL_payments_checkedGiftCode4.boost == null) {
                    dobVar.E.setVisibility(8);
                    return;
                }
                return;
            }
        }
        dobVar = dobVar2;
        if (tL_payments_checkedGiftCode4.boost == null) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View h96Var;
        Context context = viewGroup.getContext();
        rtb rtbVar = this.c;
        if (i == 1) {
            h96Var = new h96(context, rtbVar);
        } else if (i == 2) {
            h96Var = new dob(context, rtbVar);
        } else if (i == 3) {
            h96Var = new erb(context, rtbVar);
        } else if (i != 4) {
            h96Var = i != 5 ? new ej5(context, rtbVar) : new View(context);
        } else {
            h96Var = new n8(context, rtbVar);
            h96Var.setPadding(0, 0, 0, ol.M(14.0f));
        }
        return my6.h(h96Var, h96Var, -1, -2);
    }
}
