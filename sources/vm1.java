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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ vm1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        ca7 ca7Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                hw1 hw1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hw1Var.r);
                hw1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                hw1 hw1Var2 = this.b;
                da6.i1(hw1Var2, hw1Var2.S1, hw1Var2.T1, hw1Var2.l6, false);
                break;
            case 2:
                hw1 hw1Var3 = this.b;
                if (hw1Var3.Z3 != null) {
                    hw1Var3.pc(!hw1Var3.Hd.f);
                    break;
                }
                break;
            case 3:
                this.b.Lb(!r0.D0.O);
                break;
            case 4:
                hw1 hw1Var4 = this.b;
                os1 os1Var = hw1Var4.X1;
                if (os1Var != null) {
                    os1Var.setReversed(true);
                    hw1Var4.X1.getAdapter().l0 = true;
                    hw1Var4.z5();
                }
                hw1Var4.h3.setVisibility(8);
                hw1Var4.i3.setVisibility(8);
                hw1Var4.C3 = true;
                hw1Var4.D3 = null;
                hw1Var4.E3 = null;
                hw1Var4.k0.setSearchFieldHint(jh6.M0(2131745413, null));
                hw1Var4.k0.setSearchFieldCaption(jh6.M0(2131745422, null));
                am.H3(hw1Var4.k0.getSearchField());
                hw1Var4.k0.o();
                break;
            case 5:
                hw1 hw1Var5 = this.b;
                if (hw1Var5.getParentActivity() != null) {
                    t7 t7Var = hw1Var5.k0;
                    if (t7Var != null) {
                        am.w1(t7Var.getSearchField());
                    }
                    hw1Var5.showDialog((vy0) ck.o(hw1Var5.getParentActivity(), new pt1(hw1Var5), hw1Var5.Ha).a);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                hw1 hw1Var6 = this.b;
                ck.g0(hw1Var6, hw1Var6.l6, hw1Var6.f, hw1Var6.e, hw1Var6.h, hw1Var6.c2.getTag(R.id.object_tag) != null, hw1Var6.s8, new lo1(hw1Var6, b), hw1Var6.Ha);
                break;
            case 8:
                this.b.z8();
                break;
            case 9:
                hw1 hw1Var7 = this.b;
                if (hw1Var7.r4 != null) {
                    z6c z6cVar = hw1Var7.getMessagesController().j4;
                    long j = hw1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = hw1Var7.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    z6cVar.z(i3, j, false);
                } else {
                    z = false;
                }
                hw1Var7.Dd();
                hw1Var7.Rc(z);
                hw1Var7.Cd(true);
                break;
            case 10:
                hw1 hw1Var8 = this.b;
                long j2 = hw1Var8.l6;
                if (hw1Var8.h != null) {
                    j2 = hw1Var8.f.id;
                }
                hw1Var8.ad = false;
                hw1Var8.getMessagesController().f2(j2, hw1Var8.f, hw1Var8.e);
                hw1Var8.Cd(true);
                hw1Var8.Zc(true);
                break;
            case 11:
                hw1 hw1Var9 = this.b;
                hw1Var9.R4 = true;
                if (!hw1Var9.k8() || hw1Var9.x4) {
                    int i4 = hw1Var9.Z4;
                    if (i4 != 0) {
                        if (hw1Var9.V4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) j10.g(1, hw1Var9.V4)).intValue()) {
                            i = ((Integer) hw1Var9.V4.get(0)).intValue() + 1;
                            hw1Var9.c5 = true;
                        } else {
                            hw1Var9.c5 = false;
                            i = i4 - 1;
                        }
                        hw1Var9.b5 = i;
                        if (!hw1Var9.c5) {
                            i = -i;
                        }
                        hw1Var9.k(i4, 0, true, 0, true, i);
                        hw1Var9.fd();
                        break;
                    }
                } else {
                    hw1Var9.k((int) hw1Var9.s4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.ya(false);
                break;
            case 13:
                this.b.y8();
                break;
            case 14:
                hw1 hw1Var10 = this.b;
                hw1Var10.showDialog(new os8((e) hw1Var10, 28, true));
                break;
            case 15:
                hw1 hw1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", hw1Var11.a());
                hw1Var11.presentFragment(new jt1(bundle2));
                break;
            case 16:
                this.b.H8();
                break;
            case 17:
                this.b.O9();
                break;
            case 18:
                this.b.P9();
                break;
            case 19:
                this.b.ra(false);
                break;
            case 20:
                hw1 hw1Var12 = this.b;
                SparseArray[] sparseArrayArr = hw1Var12.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (ca7Var == null && sparseArrayArr[i5].size() != 0) {
                        ca7Var = (ca7) hw1Var12.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    hw1Var12.p6[i5].clear();
                    hw1Var12.q6[i5].clear();
                }
                hw1Var12.C7();
                if (ca7Var != null && ((i2 = ca7Var.k.id) > 0 || (i2 < 0 && hw1Var12.h != null))) {
                    hw1Var12.fc(ca7Var);
                }
                hw1Var12.jd(0, true);
                hw1Var12.Jd(false);
                hw1Var12.wd();
                break;
            case 21:
                this.b.N5(true);
                break;
            case 22:
                hw1 hw1Var13 = this.b;
                ca7 ca7Var2 = hw1Var13.v5;
                if (ca7Var2 != null) {
                    hw1Var13.Z9(ca7Var2, false, false);
                    v11.t(hw1Var13.getParentActivity(), Uri.parse(hw1Var13.v5.T0), true, false, false, null, null, false, hw1Var13.getMessagesController().n4.K2.f, false, false);
                    break;
                }
                break;
            case 23:
                hw1 hw1Var14 = this.b;
                if (am.g(hw1Var14.v5.W0)) {
                    new m41(x21.a(hw1Var14.getParentActivity()), hw1Var14.Ha).i(jh6.M0(2131743766, null)).j();
                    break;
                }
                break;
            case 24:
                hw1 hw1Var15 = this.b;
                if (am.g(hw1Var15.v5.X0)) {
                    new m41(x21.a(hw1Var15.getParentActivity()), hw1Var15.Ha).i(jh6.M0(2131743766, null)).j();
                    break;
                }
                break;
            case 25:
                this.b.M8();
                break;
            case 26:
                hw1 hw1Var16 = this.b;
                if (hw1Var16.m1 != null && hw1Var16.getParentActivity() != null) {
                    vy0 h = gp9.h(1, null, hw1Var16.m1.getContext(), false);
                    Activity parentActivity = hw1Var16.getParentActivity();
                    fw1 fw1Var = hw1Var16.Ha;
                    final dz8 dz8Var = new dz8(parentActivity, (byte) 11);
                    LinearLayout l = ku2.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(jh6.M0(2131744830, null));
                    textView.setTypeface(am.o());
                    int i6 = jwb.G6;
                    hxb.X(textView, i6, fw1Var);
                    textView.setTextSize(1, 20.0f);
                    hc6 hc6Var = new hc6(parentActivity, fw1Var);
                    hc6Var.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description1"), fw1Var, null));
                    hxb.G(hc6Var, jwb.Xc, fw1Var);
                    hxb.X(hc6Var, i6, fw1Var);
                    hc6Var.setTextSize(1, 14.0f);
                    hc6Var.setLineSpacing(am.M(2.0f), 1.0f);
                    hc6Var.setOnLinkPressListener(new gc6() { // from class: yxa
                        @Override // gc6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            dz8 dz8Var2 = dz8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                            }
                        }
                    });
                    hc6 hc6Var2 = new hc6(parentActivity, null);
                    hc6Var2.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description2"), fw1Var, null));
                    hxb.X(hc6Var2, i6, fw1Var);
                    hc6Var2.setTextSize(1, 14.0f);
                    hc6Var2.setLineSpacing(am.M(2.0f), 1.0f);
                    hc6Var2.setOnLinkPressListener(new gc6() { // from class: yxa
                        @Override // gc6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            dz8 dz8Var2 = dz8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                            }
                        }
                    });
                    hc6 hc6Var3 = new hc6(parentActivity, null);
                    hc6Var3.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description3"), fw1Var, null));
                    hxb.X(hc6Var3, i6, fw1Var);
                    hc6Var3.setTextSize(1, 14.0f);
                    hc6Var3.setLineSpacing(am.M(2.0f), 1.0f);
                    hc6Var3.setOnLinkPressListener(new gc6() { // from class: yxa
                        @Override // gc6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            dz8 dz8Var2 = dz8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(dz8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = jwb.Di;
                    paint.setColor(jwb.w0(i7, fw1Var));
                    paint.setStrokeWidth(am.M(1.0f));
                    ny0 ny0Var = new ny0(parentActivity, paint);
                    ny0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    ny0Var.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                    ny0Var.setText(jh6.M0(2131744831, null));
                    hxb.X(ny0Var, i7, fw1Var);
                    int i8 = jwb.h5;
                    pg0 e = awb.e(jwb.w0(i8, fw1Var), 4.0f);
                    dxb M = hxb.M(i8);
                    dxb e2 = hxb.e(i8);
                    ny0Var.setBackground(e);
                    hxb.j(ny0Var, e, M, e2, fw1Var);
                    ny0Var.setTextSize(1, 14.0f);
                    ny0Var.setGravity(16);
                    hc6 hc6Var4 = new hc6(parentActivity, null);
                    hc6Var4.setText(am.K2(jh6.N0("SponsoredMessageInfo2Description4"), fw1Var, null));
                    hc6Var4.setLineSpacing(am.M(2.0f), 1.0f);
                    hxb.X(hc6Var4, i6, fw1Var);
                    hc6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(textView);
                    hc6Var.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var, b1f.t(-1, -2, 0, 0, 18, 0, 0));
                    hc6Var2.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var2, b1f.t(-1, -2, 0, 0, 24, 0, 0));
                    hc6Var3.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var3, b1f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(ny0Var, b1f.t(-2, 34, 1, 22, 14, 22, 0));
                    hc6Var4.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                    l.addView(hc6Var4, b1f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(dz8Var.getContext());
                    scrollView.addView(l);
                    dz8Var.addView(scrollView, b1f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = dz8Var;
                    h.show();
                    break;
                }
                break;
            case 27:
                hw1 hw1Var17 = this.b;
                ca7 ca7Var3 = hw1Var17.H5;
                if (ca7Var3 != null) {
                    hw1Var17.k(ca7Var3.f1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                hw1 hw1Var18 = this.b;
                hw1Var18.Ca(hw1Var18.j8() ? "" : null);
                break;
            default:
                hw1 hw1Var19 = this.b;
                hw1Var19.j6();
                hw1Var19.N3.m(hw1Var19.l6, jh6.M0(2131752855, null), 18);
                break;
        }
    }
}
