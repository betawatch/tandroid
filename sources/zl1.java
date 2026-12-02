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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ zl1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        final byte b = 2;
        z77 z77Var = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (this.a) {
            case 0:
                ov1 ov1Var = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ov1Var.r);
                ov1Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 1:
                ov1 ov1Var2 = this.b;
                o76.i1(ov1Var2, ov1Var2.S1, ov1Var2.T1, ov1Var2.l6, false);
                break;
            case 2:
                ov1 ov1Var3 = this.b;
                if (ov1Var3.Z3 != null) {
                    ov1Var3.mc(!ov1Var3.yd.f);
                    break;
                }
                break;
            case 3:
                this.b.Jb(!r0.D0.O);
                break;
            case 4:
                ov1 ov1Var4 = this.b;
                sr1 sr1Var = ov1Var4.X1;
                if (sr1Var != null) {
                    sr1Var.setReversed(true);
                    ov1Var4.X1.getAdapter().l0 = true;
                    ov1Var4.y5();
                }
                ov1Var4.h3.setVisibility(8);
                ov1Var4.i3.setVisibility(8);
                ov1Var4.C3 = true;
                ov1Var4.D3 = null;
                ov1Var4.E3 = null;
                ov1Var4.k0.setSearchFieldHint(ue6.M0(2131745472, null));
                ov1Var4.k0.setSearchFieldCaption(ue6.M0(2131745481, null));
                gl.F3(ov1Var4.k0.getSearchField());
                ov1Var4.k0.o();
                break;
            case 5:
                ov1 ov1Var5 = this.b;
                if (ov1Var5.getParentActivity() != null) {
                    r7 r7Var = ov1Var5.k0;
                    if (r7Var != null) {
                        gl.u1(r7Var.getSearchField());
                    }
                    ov1Var5.showDialog((yx0) ij.o(ov1Var5.getParentActivity(), new ws1(ov1Var5), ov1Var5.Da).a);
                    break;
                }
                break;
            case 6:
                this.b.finishPreviewFragment();
                break;
            case 7:
                ov1 ov1Var6 = this.b;
                ij.g0(ov1Var6, ov1Var6.l6, ov1Var6.f, ov1Var6.e, ov1Var6.h, ov1Var6.c2.getTag(R.id.object_tag) != null, ov1Var6.s8, new qn1(ov1Var6, b), ov1Var6.Da);
                break;
            case 8:
                this.b.y8();
                break;
            case 9:
                ov1 ov1Var7 = this.b;
                if (ov1Var7.r4 != null) {
                    x3c x3cVar = ov1Var7.getMessagesController().h4;
                    long j = ov1Var7.e.id;
                    TLRPC.TL_forumTopic tL_forumTopic = ov1Var7.r4;
                    int i3 = tL_forumTopic.id;
                    z = false;
                    tL_forumTopic.closed = false;
                    x3cVar.z(i3, j, false);
                } else {
                    z = false;
                }
                ov1Var7.zd();
                ov1Var7.Oc(z);
                ov1Var7.yd(true);
                break;
            case 10:
                ov1 ov1Var8 = this.b;
                long j2 = ov1Var8.l6;
                if (ov1Var8.h != null) {
                    j2 = ov1Var8.f.id;
                }
                ov1Var8.Rc = false;
                ov1Var8.getMessagesController().f2(j2, ov1Var8.f, ov1Var8.e);
                ov1Var8.yd(true);
                ov1Var8.Vc(true);
                break;
            case 11:
                ov1 ov1Var9 = this.b;
                ov1Var9.R4 = true;
                if (!ov1Var9.j8() || ov1Var9.x4) {
                    int i4 = ov1Var9.Z4;
                    if (i4 != 0) {
                        if (ov1Var9.V4.isEmpty()) {
                            i = 0;
                        } else if (i4 == ((Integer) m00.g(1, ov1Var9.V4)).intValue()) {
                            i = ((Integer) ov1Var9.V4.get(0)).intValue() + 1;
                            ov1Var9.c5 = true;
                        } else {
                            ov1Var9.c5 = false;
                            i = i4 - 1;
                        }
                        ov1Var9.b5 = i;
                        if (!ov1Var9.c5) {
                            i = -i;
                        }
                        ov1Var9.K(i4, 0, 0, i, true, true);
                        ov1Var9.bd();
                        break;
                    }
                } else {
                    ov1Var9.K((int) ov1Var9.s4, 0, 0, 0, true, true);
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
                ov1 ov1Var10 = this.b;
                ov1Var10.showDialog(new op8((e) ov1Var10, 28, true));
                break;
            case 15:
                this.b.G8();
                break;
            case 16:
                ov1 ov1Var11 = this.b;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ov1Var11.a());
                ov1Var11.presentFragment(new os1(bundle2));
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
                ov1 ov1Var12 = this.b;
                SparseArray[] sparseArrayArr = ov1Var12.o6;
                for (int i5 = 1; i5 >= 0; i5--) {
                    if (z77Var == null && sparseArrayArr[i5].size() != 0) {
                        z77Var = (z77) ov1Var12.G6[i5].get(sparseArrayArr[i5].keyAt(0));
                    }
                    sparseArrayArr[i5].clear();
                    ov1Var12.p6[i5].clear();
                    ov1Var12.q6[i5].clear();
                }
                ov1Var12.B7();
                if (z77Var != null && ((i2 = z77Var.k.id) > 0 || (i2 < 0 && ov1Var12.h != null))) {
                    ov1Var12.cc(z77Var);
                }
                ov1Var12.fd(0, true);
                ov1Var12.Fd(false);
                ov1Var12.sd();
                break;
            case 21:
                this.b.M5(true);
                break;
            case 22:
                ov1 ov1Var13 = this.b;
                z77 z77Var2 = ov1Var13.v5;
                if (z77Var2 != null) {
                    ov1Var13.Y9(z77Var2, false, false);
                    y01.t(ov1Var13.getParentActivity(), Uri.parse(ov1Var13.v5.T0), true, false, false, null, null, false, ov1Var13.getMessagesController().l4.J2.f, false, false);
                    break;
                }
                break;
            case 23:
                this.b.L8();
                break;
            case 24:
                ov1 ov1Var14 = this.b;
                if (gl.g(ov1Var14.v5.W0)) {
                    new p31(a21.a(ov1Var14.getParentActivity()), ov1Var14.Da).i(ue6.M0(2131743834, null)).j();
                    break;
                }
                break;
            case 25:
                ov1 ov1Var15 = this.b;
                if (gl.g(ov1Var15.v5.X0)) {
                    new p31(a21.a(ov1Var15.getParentActivity()), ov1Var15.Da).i(ue6.M0(2131743834, null)).j();
                    break;
                }
                break;
            case 26:
                ov1 ov1Var16 = this.b;
                if (ov1Var16.m1 != null && ov1Var16.getParentActivity() != null) {
                    yx0 h = nm9.h(1, null, ov1Var16.m1.getContext(), false);
                    Activity parentActivity = ov1Var16.getParentActivity();
                    mv1 mv1Var = ov1Var16.Da;
                    final bw8 bw8Var = new bw8(parentActivity, (byte) 11);
                    LinearLayout l = nf4.l(parentActivity, 1);
                    TextView textView = new TextView(parentActivity);
                    textView.setText(ue6.M0(2131744898, null));
                    textView.setTypeface(gl.o());
                    int i6 = etb.G6;
                    cub.X(textView, i6, mv1Var);
                    textView.setTextSize(1, 20.0f);
                    t96 t96Var = new t96(parentActivity, mv1Var);
                    t96Var.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description1"), mv1Var, null));
                    cub.G(t96Var, etb.Xc, mv1Var);
                    cub.X(t96Var, i6, mv1Var);
                    t96Var.setTextSize(1, 14.0f);
                    t96Var.setLineSpacing(gl.M(2.0f), 1.0f);
                    t96Var.setOnLinkPressListener(new s96() { // from class: tua
                        @Override // s96
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b2;
                            bw8 bw8Var2 = bw8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                            }
                        }
                    });
                    t96 t96Var2 = new t96(parentActivity, null);
                    t96Var2.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description2"), mv1Var, null));
                    cub.X(t96Var2, i6, mv1Var);
                    t96Var2.setTextSize(1, 14.0f);
                    t96Var2.setLineSpacing(gl.M(2.0f), 1.0f);
                    t96Var2.setOnLinkPressListener(new s96() { // from class: tua
                        @Override // s96
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b3;
                            bw8 bw8Var2 = bw8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                            }
                        }
                    });
                    t96 t96Var3 = new t96(parentActivity, null);
                    t96Var3.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description3"), mv1Var, null));
                    cub.X(t96Var3, i6, mv1Var);
                    t96Var3.setTextSize(1, 14.0f);
                    t96Var3.setLineSpacing(gl.M(2.0f), 1.0f);
                    t96Var3.setOnLinkPressListener(new s96() { // from class: tua
                        @Override // s96
                        public final void a(ClickableSpan clickableSpan) {
                            byte b4 = b;
                            bw8 bw8Var2 = bw8Var;
                            switch (b4) {
                                case 0:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                                case 1:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                                default:
                                    clickableSpan.onClick(bw8Var2);
                                    break;
                            }
                        }
                    });
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    int i7 = etb.Fi;
                    paint.setColor(etb.v0(i7, mv1Var));
                    paint.setStrokeWidth(gl.M(1.0f));
                    qx0 qx0Var = new qx0(parentActivity, paint);
                    qx0Var.setOnClickListener(new g6(parentActivity, (byte) 15));
                    qx0Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                    qx0Var.setText(ue6.M0(2131744899, null));
                    cub.X(qx0Var, i7, mv1Var);
                    int i8 = etb.h5;
                    rf0 e = wsb.e(etb.v0(i8, mv1Var), 4.0f);
                    ytb M = cub.M(i8);
                    ytb e2 = cub.e(i8);
                    qx0Var.setBackground(e);
                    cub.j(qx0Var, e, M, e2, mv1Var);
                    qx0Var.setTextSize(1, 14.0f);
                    qx0Var.setGravity(16);
                    t96 t96Var4 = new t96(parentActivity, null);
                    t96Var4.setText(gl.I2(ue6.N0("SponsoredMessageInfo2Description4"), mv1Var, null));
                    t96Var4.setLineSpacing(gl.M(2.0f), 1.0f);
                    cub.X(t96Var4, i6, mv1Var);
                    t96Var4.setTextSize(1, 14.0f);
                    textView.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(textView);
                    t96Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var, vxe.t(-1, -2, 0, 0, 18, 0, 0));
                    t96Var2.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var2, vxe.t(-1, -2, 0, 0, 24, 0, 0));
                    t96Var3.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var3, vxe.t(-1, -2, 0, 0, 24, 0, 0));
                    l.addView(qx0Var, vxe.t(-2, 34, 1, 22, 14, 22, 0));
                    t96Var4.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
                    l.addView(t96Var4, vxe.t(-1, -2, 0, 0, 14, 0, 0));
                    ScrollView scrollView = new ScrollView(bw8Var.getContext());
                    scrollView.addView(l);
                    bw8Var.addView(scrollView, vxe.d(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
                    h.N = bw8Var;
                    h.show();
                    break;
                }
                break;
            case 27:
                ov1 ov1Var17 = this.b;
                z77 z77Var3 = ov1Var17.H5;
                if (z77Var3 != null) {
                    ov1Var17.K(z77Var3.e1(), 0, 0, 0, true, true);
                    break;
                }
                break;
            case 28:
                ov1 ov1Var18 = this.b;
                ov1Var18.Ba(ov1Var18.i8() ? "" : null);
                break;
            default:
                ov1 ov1Var19 = this.b;
                ov1Var19.i6();
                ov1Var19.N3.m(ov1Var19.l6, ue6.M0(2131752853, null), 18);
                break;
        }
    }
}
