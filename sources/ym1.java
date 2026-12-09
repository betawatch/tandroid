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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ ym1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        pa7 pa7Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                kw1 kw1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", kw1Var.r);
                kw1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                kw1 kw1Var2 = this.b;
                fa6.i1(kw1Var2, kw1Var2.S1, kw1Var2.T1, kw1Var2.l6, false);
                break;
            case 2:
                kw1 kw1Var3 = this.b;
                if (kw1Var3.Z3 != null) {
                    kw1Var3.oc(!kw1Var3.Dd.f);
                    break;
                }
                break;
            case 3:
                this.b.Kb(!r0.D0.O);
                break;
            case 4:
                kw1 kw1Var4 = this.b;
                qs1 qs1Var = kw1Var4.X1;
                if (qs1Var != null) {
                    qs1Var.setReversed(true);
                    kw1Var4.X1.getAdapter().l0 = true;
                    kw1Var4.y5();
                }
                kw1Var4.h3.setVisibility(8);
                kw1Var4.i3.setVisibility(8);
                kw1Var4.C3 = true;
                kw1Var4.D3 = null;
                kw1Var4.E3 = null;
                kw1Var4.k0.setSearchFieldHint(kh6.M0(2131745421, null));
                kw1Var4.k0.setSearchFieldCaption(kh6.M0(2131745430, null));
                bm.H3(kw1Var4.k0.getSearchField());
                kw1Var4.k0.o();
                break;
            case 5:
                kw1 kw1Var5 = this.b;
                if (kw1Var5.getParentActivity() != null) {
                    t7 t7Var = kw1Var5.k0;
                    if (t7Var != null) {
                        bm.w1(t7Var.getSearchField());
                    }
                    kw1Var5.showDialog((vy0) dk.o(kw1Var5.getParentActivity(), new st1(kw1Var5), kw1Var5.Da).a);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                kw1 kw1Var6 = this.b;
                dk.g0(kw1Var6, kw1Var6.l6, kw1Var6.f, kw1Var6.e, kw1Var6.h, kw1Var6.c2.getTag(R.id.object_tag) != null, kw1Var6.s8, new oo1(kw1Var6, b), kw1Var6.Da);
                break;
            case 8:
                this.b.y8();
                break;
            case 9:
                kw1 kw1Var7 = this.b;
                if (kw1Var7.r4 != null) {
                    f7c f7cVar = kw1Var7.getMessagesController().j4;
                    long j = kw1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = kw1Var7.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    f7cVar.z(i3, j, false);
                } else {
                    z = false;
                }
                kw1Var7.Cd();
                kw1Var7.Qc(z);
                kw1Var7.Bd(true);
                break;
            case 10:
                kw1 kw1Var8 = this.b;
                long j2 = kw1Var8.l6;
                if (kw1Var8.h != null) {
                    j2 = kw1Var8.f.id;
                }
                kw1Var8.Wc = false;
                kw1Var8.getMessagesController().f2(j2, kw1Var8.f, kw1Var8.e);
                kw1Var8.Bd(true);
                kw1Var8.Yc(true);
                break;
            case 11:
                kw1 kw1Var9 = this.b;
                kw1Var9.R4 = true;
                if (!kw1Var9.j8() || kw1Var9.x4) {
                    int i4 = kw1Var9.Z4;
                    if (i4 != 0) {
                        if (kw1Var9.V4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) k10.g(1, kw1Var9.V4)).intValue()) {
                            i = ((Integer) kw1Var9.V4.get(0)).intValue() + 1;
                            kw1Var9.c5 = true;
                        } else {
                            kw1Var9.c5 = false;
                            i = i4 - 1;
                        }
                        kw1Var9.b5 = i;
                        if (!kw1Var9.c5) {
                            i = -i;
                        }
                        kw1Var9.k(i4, 0, true, 0, true, i);
                        kw1Var9.ed();
                        break;
                    }
                } else {
                    kw1Var9.k((int) kw1Var9.s4, 0, true, 0, true, 0);
                    break;
                }
                break;
            case 12:
                this.b.xa(false);
                break;
            case 13:
                this.b.x8();
                break;
            case 14:
                kw1 kw1Var10 = this.b;
                kw1Var10.showDialog(new ys8((e) kw1Var10, 28, true));
                break;
            case 15:
                kw1 kw1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", kw1Var11.a());
                kw1Var11.presentFragment(new mt1(bundle2));
                break;
            case 16:
                this.b.G8();
                break;
            case 17:
                this.b.N9();
                break;
            case 18:
                this.b.O9();
                break;
            case 19:
                this.b.qa(false);
                break;
            case 20:
                kw1 kw1Var12 = this.b;
                SparseArray[] sparseArrayArr = kw1Var12.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (pa7Var == null && sparseArrayArr[i5].size() != 0) {
                        pa7Var = (pa7) kw1Var12.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    kw1Var12.p6[i5].clear();
                    kw1Var12.q6[i5].clear();
                }
                kw1Var12.B7();
                if (pa7Var != null && ((i2 = pa7Var.k.id) > 0 || (i2 < 0 && kw1Var12.h != null))) {
                    kw1Var12.ec(pa7Var);
                }
                kw1Var12.id(0, true);
                kw1Var12.Id(false);
                kw1Var12.vd();
                break;
            case 21:
                this.b.M5(true);
                break;
            case 22:
                kw1 kw1Var13 = this.b;
                pa7 pa7Var2 = kw1Var13.v5;
                if (pa7Var2 != null) {
                    kw1Var13.Y9(pa7Var2, false, false);
                    v11.t(kw1Var13.getParentActivity(), Uri.parse(kw1Var13.v5.T0), true, false, false, null, null, false, kw1Var13.getMessagesController().n4.L2.f, false, false);
                    break;
                }
                break;
            case 23:
                kw1 kw1Var14 = this.b;
                if (bm.g(kw1Var14.v5.W0)) {
                    new m41(x21.a(kw1Var14.getParentActivity()), kw1Var14.Da).i(kh6.M0(2131743780, null)).j();
                    break;
                }
                break;
            case 24:
                kw1 kw1Var15 = this.b;
                if (bm.g(kw1Var15.v5.X0)) {
                    new m41(x21.a(kw1Var15.getParentActivity()), kw1Var15.Da).i(kh6.M0(2131743780, null)).j();
                    break;
                }
                break;
            case 25:
                this.b.L8();
                break;
            case 26:
                kw1 kw1Var16 = this.b;
                if (kw1Var16.m1 != null && kw1Var16.getParentActivity() != null) {
                    vy0 h = op9.h(1, null, kw1Var16.m1.getContext(), false);
                    Activity parentActivity = kw1Var16.getParentActivity();
                    iw1 iw1Var = kw1Var16.Da;
                    final mz8 mz8Var = new mz8(parentActivity, (byte) 11);
                    LinearLayout l = lu2.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(kh6.M0(2131744844, null));
                    textView.setTypeface(bm.o());
                    int i6 = nwb.G6;
                    lxb.X(textView, i6, iw1Var);
                    textView.setTextSize(1, 20.0f);
                    ic6 ic6Var = new ic6(parentActivity, iw1Var);
                    ic6Var.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description1"), iw1Var, null));
                    lxb.G(ic6Var, nwb.Xc, iw1Var);
                    lxb.X(ic6Var, i6, iw1Var);
                    ic6Var.setTextSize(1, 14.0f);
                    ic6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                    ic6Var.setOnLinkPressListener(new hc6() { // from class: eya
                        @Override // hc6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            mz8 mz8Var2 = mz8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                            }
                        }
                    });
                    ic6 ic6Var2 = new ic6(parentActivity, null);
                    ic6Var2.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description2"), iw1Var, null));
                    lxb.X(ic6Var2, i6, iw1Var);
                    ic6Var2.setTextSize(1, 14.0f);
                    ic6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
                    ic6Var2.setOnLinkPressListener(new hc6() { // from class: eya
                        @Override // hc6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            mz8 mz8Var2 = mz8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                            }
                        }
                    });
                    ic6 ic6Var3 = new ic6(parentActivity, null);
                    ic6Var3.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description3"), iw1Var, null));
                    lxb.X(ic6Var3, i6, iw1Var);
                    ic6Var3.setTextSize(1, 14.0f);
                    ic6Var3.setLineSpacing(bm.M(2.0f), 1.0f);
                    ic6Var3.setOnLinkPressListener(new hc6() { // from class: eya
                        @Override // hc6
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            mz8 mz8Var2 = mz8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(mz8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = nwb.Di;
                    paint.setColor(nwb.w0(i7, iw1Var));
                    paint.setStrokeWidth(bm.M(1.0f));
                    ny0 ny0Var = new ny0(parentActivity, paint);
                    ny0Var.setOnClickListener(new h6(parentActivity, (byte) 15));
                    ny0Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                    ny0Var.setText(kh6.M0(2131744845, null));
                    lxb.X(ny0Var, i7, iw1Var);
                    int i8 = nwb.h5;
                    pg0 e = ewb.e(nwb.w0(i8, iw1Var), 4.0f);
                    hxb M = lxb.M(i8);
                    hxb e2 = lxb.e(i8);
                    ny0Var.setBackground(e);
                    lxb.j(ny0Var, e, M, e2, iw1Var);
                    ny0Var.setTextSize(1, 14.0f);
                    ny0Var.setGravity(16);
                    ic6 ic6Var4 = new ic6(parentActivity, null);
                    ic6Var4.setText(bm.K2(kh6.N0("SponsoredMessageInfo2Description4"), iw1Var, null));
                    ic6Var4.setLineSpacing(bm.M(2.0f), 1.0f);
                    lxb.X(ic6Var4, i6, iw1Var);
                    ic6Var4.setTextSize(1, 14.0f);
                    textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(textView);
                    ic6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var, k1f.t(-1, -2, 0, 0, 18, 0, 0));
                    ic6Var2.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var2, k1f.t(-1, -2, 0, 0, 24, 0, 0));
                    ic6Var3.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var3, k1f.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(ny0Var, k1f.t(-2, 34, 1, 22, 14, 22, 0));
                    ic6Var4.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                    l.addView(ic6Var4, k1f.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(mz8Var.getContext());
                    scrollView.addView(l);
                    mz8Var.addView(scrollView, k1f.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = mz8Var;
                    h.show();
                    break;
                }
                break;
            case 27:
                kw1 kw1Var17 = this.b;
                pa7 pa7Var3 = kw1Var17.H5;
                if (pa7Var3 != null) {
                    kw1Var17.k(pa7Var3.f1(), 0, true, 0, true, 0);
                    break;
                }
                break;
            case 28:
                kw1 kw1Var18 = this.b;
                kw1Var18.Ba(kw1Var18.i8() ? "" : null);
                break;
            default:
                kw1 kw1Var19 = this.b;
                kw1Var19.i6();
                kw1Var19.N3.m(kw1Var19.l6, kh6.M0(2131752854, null), 18);
                break;
        }
    }
}
