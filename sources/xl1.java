// default package

import android.app.Activity;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ xl1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        n57 n57Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                ku1 ku1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ku1Var.r);
                ku1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                ku1 ku1Var2 = this.b;
                u56.j1(ku1Var2, ku1Var2.W1, ku1Var2.X1, ku1Var2.q6, false);
                break;
            case 2:
                ku1 ku1Var3 = this.b;
                if (ku1Var3.d4 != null) {
                    ku1Var3.Ec(!ku1Var3.Pd.f);
                    break;
                }
                break;
            case 3:
                this.b.Wb(!r0.H0.R);
                break;
            case 4:
                ku1 ku1Var4 = this.b;
                jr1 jr1Var = ku1Var4.b2;
                if (jr1Var != null) {
                    jr1Var.setReversed(true);
                    ku1Var4.b2.getAdapter().o0 = true;
                    ku1Var4.F5();
                }
                ku1Var4.l3.setVisibility(8);
                ku1Var4.m3.setVisibility(8);
                ku1Var4.G3 = true;
                ku1Var4.H3 = null;
                ku1Var4.I3 = null;
                ku1Var4.o0.setSearchFieldHint(md6.M0(2131745286, null));
                ku1Var4.o0.setSearchFieldCaption(md6.M0(2131745295, null));
                pm.J3(ku1Var4.o0.getSearchField());
                ku1Var4.o0.o();
                break;
            case 5:
                ku1 ku1Var5 = this.b;
                if (ku1Var5.getParentActivity() != null) {
                    t7 t7Var = ku1Var5.o0;
                    if (t7Var != null) {
                        pm.x1(t7Var.getSearchField());
                    }
                    ku1Var5.showDialog((ny0) sk.o(ku1Var5.getParentActivity(), new fs1(ku1Var5), ku1Var5.Na).a);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                ku1 ku1Var6 = this.b;
                sk.g0(ku1Var6, ku1Var6.q6, ku1Var6.f, ku1Var6.e, ku1Var6.h, ku1Var6.g2.getTag(R.id.object_tag) != null, ku1Var6.y8, new mn1(ku1Var6, b), ku1Var6.Na);
                break;
            case 8:
                this.b.J8();
                break;
            case 9:
                ku1 ku1Var7 = this.b;
                if (ku1Var7.v4 != null) {
                    t5f t5fVar = ku1Var7.getMessagesController().m4;
                    long j = ku1Var7.e.id;
                    xvb xvbVar = ku1Var7.v4;
                    int i3 = xvbVar.id;
                    z = false;
                    xvbVar.closed = false;
                    t5fVar.A(i3, j, false);
                } else {
                    z = false;
                }
                ku1Var7.Vd();
                ku1Var7.hd(z);
                ku1Var7.Ud(true);
                break;
            case 10:
                ku1 ku1Var8 = this.b;
                long j2 = ku1Var8.q6;
                if (ku1Var8.h != null) {
                    j2 = ku1Var8.f.id;
                }
                ku1Var8.id = false;
                ku1Var8.getMessagesController().j2(j2, ku1Var8.f, ku1Var8.e);
                ku1Var8.Ud(true);
                ku1Var8.rd(true);
                break;
            case 11:
                ku1 ku1Var9 = this.b;
                ku1Var9.W4 = true;
                if (!ku1Var9.u8() || ku1Var9.B4) {
                    int i4 = ku1Var9.e5;
                    if (i4 != 0) {
                        if (ku1Var9.a5.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) b50.g(1, ku1Var9.a5)).intValue()) {
                            i = ((Integer) ku1Var9.a5.get(0)).intValue() + 1;
                            ku1Var9.h5 = true;
                        } else {
                            ku1Var9.h5 = false;
                            i = i4 - 1;
                        }
                        ku1Var9.g5 = i;
                        if (!ku1Var9.h5) {
                            i = -i;
                        }
                        ku1Var9.m(i4, 0, true, 0, true, i);
                        ku1Var9.xd();
                        break;
                    }
                } else {
                    ku1Var9.m((int) ku1Var9.w4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.Ia(false);
                break;
            case 13:
                this.b.I8();
                break;
            case 14:
                ku1 ku1Var10 = this.b;
                ku1Var10.showDialog(new gn8((e) ku1Var10, 28, true));
                break;
            case 15:
                ku1 ku1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ku1Var11.a());
                ku1Var11.presentFragment(new as1(bundle2));
                break;
            case 16:
                this.b.R8();
                break;
            case 17:
                this.b.Y9();
                break;
            case 18:
                this.b.Z9();
                break;
            case 19:
                this.b.Ba(false);
                break;
            case 20:
                ku1 ku1Var12 = this.b;
                SparseArray[] sparseArrayArr = ku1Var12.t6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (n57Var == null && sparseArrayArr[i5].size() != 0) {
                        n57Var = (n57) ku1Var12.L6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    ku1Var12.u6[i5].clear();
                    ku1Var12.v6[i5].clear();
                }
                ku1Var12.K7();
                if (n57Var != null && ((i2 = n57Var.k.id) > 0 || (i2 < 0 && ku1Var12.h != null))) {
                    ku1Var12.uc(n57Var);
                }
                ku1Var12.Bd(0, true);
                ku1Var12.be(false);
                ku1Var12.Od();
                break;
            case 21:
                this.b.T5(true);
                break;
            case 22:
                ku1 ku1Var13 = this.b;
                n57 n57Var2 = ku1Var13.A5;
                if (n57Var2 != null) {
                    ku1Var13.ja(n57Var2, false, false);
                    i4h.t(ku1Var13.getParentActivity(), Uri.parse(ku1Var13.A5.T0), true, false, false, null, null, false, ku1Var13.getMessagesController().r4.S2.f, false, false);
                    break;
                }
                break;
            case 23:
                this.b.W8();
                break;
            case 24:
                ku1 ku1Var14 = this.b;
                if (pm.g(ku1Var14.A5.W0)) {
                    new d41(r21.a(ku1Var14.getParentActivity()), ku1Var14.Na).i(md6.M0(2131743545, null)).j();
                    break;
                }
                break;
            case 25:
                ku1 ku1Var15 = this.b;
                if (pm.g(ku1Var15.A5.X0)) {
                    new d41(r21.a(ku1Var15.getParentActivity()), ku1Var15.Na).i(md6.M0(2131743545, null)).j();
                    break;
                }
                break;
            case 26:
                ku1 ku1Var16 = this.b;
                if (ku1Var16.q1 != null && ku1Var16.getParentActivity() != null) {
                    ny0 g = s98.g(1, null, ku1Var16.q1.getContext(), false);
                    Activity parentActivity = ku1Var16.getParentActivity();
                    iu1 iu1Var = ku1Var16.Na;
                    final eg8 eg8Var = new eg8(parentActivity, (byte) 16);
                    LinearLayout n = vd4.n(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(md6.M0(2131744671, null));
                    textView.setTypeface(pm.o());
                    int i6 = eve.A6;
                    fwe.X(textView, i6, iu1Var);
                    textView.setTextSize(1, 20.0f);
                    x76 x76Var = new x76(parentActivity, iu1Var);
                    x76Var.setText(pm.M2(md6.N0("SponsoredMessageInfo2Description1"), iu1Var, null));
                    fwe.G(x76Var, eve.Rc, iu1Var);
                    fwe.X(x76Var, i6, iu1Var);
                    x76Var.setTextSize(1, 14.0f);
                    x76Var.setLineSpacing(pm.M(2.0f), 1.0f);
                    x76Var.setOnLinkPressListener(new w76() { // from class: doa
                        @Override // w76
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            eg8 eg8Var2 = eg8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                            }
                        }
                    });
                    x76 x76Var2 = new x76(parentActivity, null);
                    x76Var2.setText(pm.M2(md6.N0("SponsoredMessageInfo2Description2"), iu1Var, null));
                    fwe.X(x76Var2, i6, iu1Var);
                    x76Var2.setTextSize(1, 14.0f);
                    x76Var2.setLineSpacing(pm.M(2.0f), 1.0f);
                    x76Var2.setOnLinkPressListener(new w76() { // from class: doa
                        @Override // w76
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            eg8 eg8Var2 = eg8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                            }
                        }
                    });
                    x76 x76Var3 = new x76(parentActivity, null);
                    x76Var3.setText(pm.M2(md6.N0("SponsoredMessageInfo2Description3"), iu1Var, null));
                    fwe.X(x76Var3, i6, iu1Var);
                    x76Var3.setTextSize(1, 14.0f);
                    x76Var3.setLineSpacing(pm.M(2.0f), 1.0f);
                    x76Var3.setOnLinkPressListener(new w76() { // from class: doa
                        @Override // w76
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            eg8 eg8Var2 = eg8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(eg8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = eve.xi;
                    paint.setColor(eve.u0(i7, iu1Var));
                    paint.setStrokeWidth(pm.M(1.0f));
                    fy0 fy0Var = new fy0(parentActivity, paint);
                    fy0Var.setOnClickListener(new i6(parentActivity, (byte) 18));
                    fy0Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                    fy0Var.setText(md6.M0(2131744672, null));
                    fwe.X(fy0Var, i7, iu1Var);
                    int i8 = eve.b5;
                    km9 e = wue.e(eve.u0(i8, iu1Var), 4.0f);
                    bwe M = fwe.M(i8);
                    bwe e2 = fwe.e(i8);
                    fy0Var.setBackground(e);
                    fwe.j(fy0Var, e, M, e2, iu1Var);
                    fy0Var.setTextSize(1, 14.0f);
                    fy0Var.setGravity(16);
                    x76 x76Var4 = new x76(parentActivity, null);
                    x76Var4.setText(pm.M2(md6.N0("SponsoredMessageInfo2Description4"), iu1Var, null));
                    x76Var4.setLineSpacing(pm.M(2.0f), 1.0f);
                    fwe.X(x76Var4, i6, iu1Var);
                    x76Var4.setTextSize(1, 14.0f);
                    textView.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(textView);
                    x76Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(x76Var, f2i.t(-1, -2, 0, 0, 18, 0, 0));
                    x76Var2.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(x76Var2, f2i.t(-1, -2, 0, 0, 24, 0, 0));
                    x76Var3.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(x76Var3, f2i.t(-1, -2, 0, 0, 24, 0, 0));
                    n.addView(fy0Var, f2i.t(-2, 34, 1, 22, 14, 22, 0));
                    x76Var4.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
                    n.addView(x76Var4, f2i.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(eg8Var.getContext());
                    scrollView.addView(n);
                    eg8Var.addView(scrollView, f2i.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    g.Q = eg8Var;
                    g.show();
                    break;
                }
                break;
            case 27:
                ku1 ku1Var17 = this.b;
                n57 n57Var3 = ku1Var17.M5;
                if (n57Var3 != null) {
                    ku1Var17.m(n57Var3.j1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                ku1 ku1Var18 = this.b;
                ku1Var18.Ma(ku1Var18.t8() ? "" : null);
                break;
            default:
                ku1 ku1Var19 = this.b;
                ku1Var19.o6();
                ku1Var19.R3.m(ku1Var19.q6, md6.M0(2131752823, null), 18);
                break;
        }
    }
}
