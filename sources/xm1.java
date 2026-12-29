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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ xm1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        dc7 dc7Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yv1Var.r);
                yv1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                yv1 yv1Var2 = this.b;
                kb6.j1(yv1Var2, yv1Var2.W1, yv1Var2.X1, yv1Var2.q6, false);
                break;
            case 2:
                yv1 yv1Var3 = this.b;
                if (yv1Var3.d4 != null) {
                    yv1Var3.Ec(!yv1Var3.Pd.f);
                    break;
                }
                break;
            case 3:
                this.b.Wb(!r0.H0.R);
                break;
            case 4:
                yv1 yv1Var4 = this.b;
                ls1 ls1Var = yv1Var4.b2;
                if (ls1Var != null) {
                    ls1Var.setReversed(true);
                    yv1Var4.b2.getAdapter().o0 = true;
                    yv1Var4.F5();
                }
                yv1Var4.l3.setVisibility(8);
                yv1Var4.m3.setVisibility(8);
                yv1Var4.G3 = true;
                yv1Var4.H3 = null;
                yv1Var4.I3 = null;
                yv1Var4.o0.setSearchFieldHint(fj6.M0(2131745286, null));
                yv1Var4.o0.setSearchFieldCaption(fj6.M0(2131745295, null));
                nm.J3(yv1Var4.o0.getSearchField());
                yv1Var4.o0.o();
                break;
            case 5:
                yv1 yv1Var5 = this.b;
                if (yv1Var5.getParentActivity() != null) {
                    r7 r7Var = yv1Var5.o0;
                    if (r7Var != null) {
                        nm.x1(r7Var.getSearchField());
                    }
                    yv1Var5.showDialog((dz0) qk.o(yv1Var5.getParentActivity(), new mt1(yv1Var5), yv1Var5.Na).b);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                yv1 yv1Var6 = this.b;
                qk.g0(yv1Var6, yv1Var6.q6, yv1Var6.f, yv1Var6.e, yv1Var6.h, yv1Var6.g2.getTag(R.id.object_tag) != null, yv1Var6.y8, new oo1(yv1Var6, b), yv1Var6.Na);
                break;
            case 8:
                this.b.J8();
                break;
            case 9:
                yv1 yv1Var7 = this.b;
                if (yv1Var7.v4 != null) {
                    wwe wweVar = yv1Var7.getMessagesController().m4;
                    long j = yv1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = yv1Var7.v4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    wweVar.A(i3, j, false);
                } else {
                    z = false;
                }
                yv1Var7.Vd();
                yv1Var7.hd(z);
                yv1Var7.Ud(true);
                break;
            case 10:
                yv1 yv1Var8 = this.b;
                long j2 = yv1Var8.q6;
                if (yv1Var8.h != null) {
                    j2 = yv1Var8.f.id;
                }
                yv1Var8.id = false;
                yv1Var8.getMessagesController().j2(j2, yv1Var8.f, yv1Var8.e);
                yv1Var8.Ud(true);
                yv1Var8.rd(true);
                break;
            case 11:
                yv1 yv1Var9 = this.b;
                yv1Var9.W4 = true;
                if (!yv1Var9.u8() || yv1Var9.B4) {
                    int i4 = yv1Var9.e5;
                    if (i4 != 0) {
                        if (yv1Var9.a5.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) h50.g(1, yv1Var9.a5)).intValue()) {
                            i = ((Integer) yv1Var9.a5.get(0)).intValue() + 1;
                            yv1Var9.h5 = true;
                        } else {
                            yv1Var9.h5 = false;
                            i = i4 - 1;
                        }
                        yv1Var9.g5 = i;
                        if (!yv1Var9.h5) {
                            i = -i;
                        }
                        yv1Var9.l(i4, 0, true, 0, true, i);
                        yv1Var9.xd();
                        break;
                    }
                } else {
                    yv1Var9.l((int) yv1Var9.w4, 0, true, 0, true, 0);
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
                yv1 yv1Var10 = this.b;
                yv1Var10.showDialog(new dv8((e) yv1Var10, 28, true));
                break;
            case 15:
                yv1 yv1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", yv1Var11.a());
                yv1Var11.presentFragment(new ft1(bundle2));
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
                yv1 yv1Var12 = this.b;
                SparseArray[] sparseArrayArr = yv1Var12.t6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (dc7Var == null && sparseArrayArr[i5].size() != 0) {
                        dc7Var = (dc7) yv1Var12.L6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    yv1Var12.u6[i5].clear();
                    yv1Var12.v6[i5].clear();
                }
                yv1Var12.K7();
                if (dc7Var != null && ((i2 = dc7Var.k.id) > 0 || (i2 < 0 && yv1Var12.h != null))) {
                    yv1Var12.uc(dc7Var);
                }
                yv1Var12.Bd(0, true);
                yv1Var12.be(false);
                yv1Var12.Od();
                break;
            case 21:
                this.b.T5(true);
                break;
            case 22:
                yv1 yv1Var13 = this.b;
                dc7 dc7Var2 = yv1Var13.A5;
                if (dc7Var2 != null) {
                    yv1Var13.ja(dc7Var2, false, false);
                    f21.t(yv1Var13.getParentActivity(), Uri.parse(yv1Var13.A5.T0), true, false, false, null, null, false, yv1Var13.getMessagesController().r4.S2.f, false, false);
                    break;
                }
                break;
            case 23:
                yv1 yv1Var14 = this.b;
                if (nm.g(yv1Var14.A5.W0)) {
                    new v41(i31.a(yv1Var14.getParentActivity()), yv1Var14.Na).i(fj6.M0(2131743609, null)).j();
                    break;
                }
                break;
            case 24:
                yv1 yv1Var15 = this.b;
                if (nm.g(yv1Var15.A5.X0)) {
                    new v41(i31.a(yv1Var15.getParentActivity()), yv1Var15.Na).i(fj6.M0(2131743609, null)).j();
                    break;
                }
                break;
            case 25:
                this.b.W8();
                break;
            case 26:
                yv1 yv1Var16 = this.b;
                if (yv1Var16.q1 != null && yv1Var16.getParentActivity() != null) {
                    dz0 h = y69.h(1, null, yv1Var16.q1.getContext(), false);
                    Activity parentActivity = yv1Var16.getParentActivity();
                    wv1 wv1Var = yv1Var16.Na;
                    final sn8 sn8Var = new sn8(parentActivity, (byte) 16);
                    LinearLayout m = sh4.m(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(fj6.M0(2131744674, null));
                    textView.setTypeface(nm.o());
                    int i6 = yle.A6;
                    ane.X(textView, i6, wv1Var);
                    textView.setTextSize(1, 20.0f);
                    od6 od6Var = new od6(parentActivity, wv1Var);
                    od6Var.setText(nm.M2(fj6.N0("SponsoredMessageInfo2Description1"), wv1Var, null));
                    ane.G(od6Var, yle.Rc, wv1Var);
                    ane.X(od6Var, i6, wv1Var);
                    od6Var.setTextSize(1, 14.0f);
                    od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                    od6Var.setOnLinkPressListener(new nd6() { // from class: rza
                        @Override // nd6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            sn8 sn8Var2 = sn8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                            }
                        }
                    });
                    od6 od6Var2 = new od6(parentActivity, null);
                    od6Var2.setText(nm.M2(fj6.N0("SponsoredMessageInfo2Description2"), wv1Var, null));
                    ane.X(od6Var2, i6, wv1Var);
                    od6Var2.setTextSize(1, 14.0f);
                    od6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
                    od6Var2.setOnLinkPressListener(new nd6() { // from class: rza
                        @Override // nd6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            sn8 sn8Var2 = sn8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                            }
                        }
                    });
                    od6 od6Var3 = new od6(parentActivity, null);
                    od6Var3.setText(nm.M2(fj6.N0("SponsoredMessageInfo2Description3"), wv1Var, null));
                    ane.X(od6Var3, i6, wv1Var);
                    od6Var3.setTextSize(1, 14.0f);
                    od6Var3.setLineSpacing(nm.M(2.0f), 1.0f);
                    od6Var3.setOnLinkPressListener(new nd6() { // from class: rza
                        @Override // nd6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            sn8 sn8Var2 = sn8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(sn8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = yle.xi;
                    paint.setColor(yle.u0(i7, wv1Var));
                    paint.setStrokeWidth(nm.M(1.0f));
                    vy0 vy0Var = new vy0(parentActivity, paint);
                    vy0Var.setOnClickListener(new g6(parentActivity, (byte) 17));
                    vy0Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
                    vy0Var.setText(fj6.M0(2131744675, null));
                    ane.X(vy0Var, i7, wv1Var);
                    int i8 = yle.b5;
                    qw9 e = qle.e(yle.u0(i8, wv1Var), 4.0f);
                    wme M = ane.M(i8);
                    wme e2 = ane.e(i8);
                    vy0Var.setBackground(e);
                    ane.j(vy0Var, e, M, e2, wv1Var);
                    vy0Var.setTextSize(1, 14.0f);
                    vy0Var.setGravity(16);
                    od6 od6Var4 = new od6(parentActivity, null);
                    od6Var4.setText(nm.M2(fj6.N0("SponsoredMessageInfo2Description4"), wv1Var, null));
                    od6Var4.setLineSpacing(nm.M(2.0f), 1.0f);
                    ane.X(od6Var4, i6, wv1Var);
                    od6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(textView);
                    od6Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(od6Var, euh.t(-1, -2, 0, 0, 18, 0, 0));
                    od6Var2.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(od6Var2, euh.t(-1, -2, 0, 0, 24, 0, 0));
                    od6Var3.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(od6Var3, euh.t(-1, -2, 0, 0, 24, 0, 0));
                    m.addView(vy0Var, euh.t(-2, 34, 1, 22, 14, 22, 0));
                    od6Var4.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                    m.addView(od6Var4, euh.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(sn8Var.getContext());
                    scrollView.addView(m);
                    sn8Var.addView(scrollView, euh.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.Q = sn8Var;
                    h.show();
                    break;
                }
                break;
            case 27:
                yv1 yv1Var17 = this.b;
                dc7 dc7Var3 = yv1Var17.M5;
                if (dc7Var3 != null) {
                    yv1Var17.l(dc7Var3.j1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                yv1 yv1Var18 = this.b;
                yv1Var18.Ma(yv1Var18.t8() ? "" : null);
                break;
            default:
                yv1 yv1Var19 = this.b;
                yv1Var19.o6();
                yv1Var19.R3.m(yv1Var19.q6, fj6.M0(2131752823, null), 18);
                break;
        }
    }
}
