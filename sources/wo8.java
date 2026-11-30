// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class wo8 extends oy0 implements hq7 {
    public final int[] A2;
    public float B2;
    public boolean C2;
    public ValueAnimator D2;
    public boolean E2;
    public boolean F2;
    public FrameLayout G2;
    public final FrameLayout H2;
    public FrameLayout I2;
    public v86[] J2;
    public v86 K2;
    public final ArrayList S1;
    public int T1;
    public final TLRPC.User U1;
    public final hy4 V1;
    public final TL_stars.StarGift W1;
    public boolean X1;
    public final jo8 Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public final uk4 j2;
    public final lo8 k2;
    public vb l2;
    public t94 m2;
    public lsb n2;
    public final e o2;
    public Integer p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public float u2;
    public View v2;
    public View w2;
    public TLRPC.InputStickerSet x2;
    public TLRPC.TL_emojiStatusCollectible y2;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo8(e eVar, int i, TLRPC.User user, hy4 hy4Var, TL_stars.StarGift starGift, trb trbVar) {
        super(eVar, false, false, trbVar);
        byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.S1 = arrayList;
        this.A2 = new int[2];
        this.B2 = 0.0f;
        J();
        this.o2 = eVar;
        this.u1 = 0.26f;
        this.U1 = user;
        this.T1 = i;
        this.V1 = hy4Var;
        this.W1 = starGift;
        this.Y1 = new jo8(getContext(), null);
        PremiumPreviewFragment.q0(i, arrayList);
        if (hy4Var != null || wec.h(i).p()) {
            this.G2.setVisibility(8);
        }
        lo8 lo8Var = new lo8(xrb.Ck, xrb.Dk, xrb.Ek, xrb.Fk, null);
        this.k2 = lo8Var;
        lo8Var.m = true;
        lo8Var.o = 1.0f;
        lo8Var.p = 0.0f;
        lo8Var.q = 0.0f;
        lo8Var.b = 0.0f;
        lo8Var.c = 0.0f;
        g1();
        this.n1.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
        this.n1.setOnItemClickListener(new ro8(this, i, eVar, b));
        qu6.d0(i).q1();
        PremiumPreviewFragment.v0("profile");
        uk4 uk4Var = new uk4(getContext());
        this.j2 = uk4Var;
        this.c.addView(uk4Var, rwe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.H2 = frameLayout;
        this.b.addView(frameLayout, rwe.e(-1, lq7.V1, 87));
    }

    @Override // oy0
    public final void O0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.S1;
            if (i3 >= arrayList.size()) {
                this.Z1 = i4;
                this.c.getLocationOnScreen(this.A2);
                return;
            }
            fp8 fp8Var = (fp8) arrayList.get(i3);
            jo8 jo8Var = this.Y1;
            jo8Var.a(fp8Var, false);
            jo8Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            ((fp8) arrayList.get(i3)).e = i4;
            i4 += jo8Var.getMeasuredHeight();
            i3++;
        }
    }

    @Override // oy0
    public final void Q0(rqa rqaVar) {
        this.T1 = wec.t0;
        zn8 zn8Var = new zn8(this.J0, getContext(), false);
        zn8Var.b(PremiumPreviewFragment.r0(this.T1, null), new tt7(this, (byte) 24), false);
        this.G2 = new FrameLayout(getContext());
        View view = new View(getContext());
        vsb.h(xrb.d7, this.J0, view);
        this.G2.addView(view, rwe.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        hl.U3(view, true, 1.0f, true, false);
        if (wec.h(this.T1).p() || (this instanceof mp8)) {
            return;
        }
        this.G2.addView(zn8Var, rwe.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        vsb.h(xrb.h5, this.J0, this.G2);
        rqaVar.addView(this.G2, rwe.e(-1, 68, 80));
    }

    @Override // nx0
    public final void W(Canvas canvas) {
        View view = this.w2;
        if (view != null) {
            view.setVisibility(this.C2 ? 4 : 0);
        }
        if (this.v2 == null || !this.C2) {
            return;
        }
        View view2 = this.w2;
        View view3 = view2 == null ? this.m2 : view2;
        if (view3 == view2) {
            view2.setVisibility(0);
        }
        canvas.save();
        float[] fArr = {this.q2, this.r2};
        this.v2.getMatrix().mapPoints(fArr);
        View view4 = this.v2;
        Drawable rightDrawable = view4 instanceof xpa ? ((xpa) view4).getRightDrawable() : view4 instanceof fc2 ? ((fc2) view4).Da : null;
        if (rightDrawable == null) {
            canvas.restore();
            return;
        }
        int[] iArr = this.A2;
        float f = (-iArr[0]) + this.s2 + fArr[0];
        float f2 = (-iArr[1]) + this.t2 + fArr[1];
        if (hl.P1()) {
            ViewGroup view5 = this.o2.getParentLayout().getView();
            f += view5.getX() + view5.getPaddingLeft();
            f2 += view5.getY() + view5.getPaddingTop();
        }
        float intrinsicWidth = this.u2 * rightDrawable.getIntrinsicWidth();
        float measuredHeight = view3.getMeasuredHeight() * 0.8f;
        float f3 = measuredHeight / intrinsicWidth;
        float f4 = intrinsicWidth / measuredHeight;
        float measuredWidth = view3.getMeasuredWidth() / 2.0f;
        for (View view6 = view3; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
            measuredWidth += view6.getX();
        }
        float measuredHeight2 = (view3.getMeasuredHeight() / 2.0f) + ((View) view3.getParent().getParent()).getY() + ((View) view3.getParent()).getY() + view3.getY() + 0.0f;
        float S1 = hl.S1(f, measuredWidth, v43.h.getInterpolation(this.B2));
        float S12 = hl.S1(f2, measuredHeight2, this.B2);
        float f5 = this.u2;
        float f6 = this.B2;
        float f7 = (f3 * f6) + ((1.0f - f6) * f5);
        canvas.save();
        canvas.scale(f7, f7, S1, S12);
        int i = (int) S1;
        int i2 = (int) S12;
        rightDrawable.setBounds(dp1.A(2, i, rightDrawable), dp1.y(2, i2, rightDrawable), dp1.w(2, i, rightDrawable), dp1.i(2, i2, rightDrawable));
        rightDrawable.setAlpha((int) ((1.0f - Utilities.i(this.B2, 1.0f, 0.0f)) * 255.0f));
        rightDrawable.draw(canvas);
        rightDrawable.setAlpha(0);
        canvas.restore();
        float S13 = hl.S1(f4, 1.0f, this.B2);
        canvas.scale(S13, S13, S1, S12);
        jl9.m(view3.getMeasuredHeight(), 2.0f, S12, S1 - (view3.getMeasuredWidth() / 2.0f), canvas);
        view3.draw(canvas);
        canvas.restore();
    }

    public void a1(lsb lsbVar) {
        lsbVar.addView(this.w2, rwe.q(lq7.V1, lq7.V1, 1.0f, 17, 10, 10, 10, 10));
    }

    public int b1() {
        return 0;
    }

    public View d1(Context context, int i) {
        return null;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == lq7.B0 && (inputStickerSet = this.x2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            f1(true);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        lq7.e().k(lq7.k1, 4);
        ValueAnimator valueAnimator = this.D2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        uk4 uk4Var = this.j2;
        if (uk4Var.c) {
            uk4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    public final SpannableStringBuilder e1(String str) {
        Integer num = this.p2;
        return num == null ? hl.N2(str, xrb.u6, this.J0, null, false) : hl.L2(str, num.intValue(), null);
    }

    public void f1(boolean z) {
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder;
        v86[] v86VarArr = this.J2;
        if (v86VarArr == null || this.K2 == null) {
            return;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.y2;
        byte b = 2;
        TLRPC.User user = this.U1;
        byte b2 = 0;
        if (tL_emojiStatusCollectible != null) {
            String str = tL_emojiStatusCollectible.title;
            int lastIndexOf = str.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str = str.substring(0, lastIndexOf);
            }
            this.J2[0].setText(hl.O2(xd6.a0(null, null, 2131743864, ig3.t(user), str), -1, 0, new po8(this, b2), null));
            this.K2.setText(hl.T2(xd6.M0(2131743862, null)));
        } else if (this.x2 != null) {
            CharSequence e1 = e1(xd6.a0(null, null, 2131743861, wv2.m(0, user.first_name, user.last_name), "<STICKERSET>"));
            try {
                e1 = bw3.m(e1, this.J2[0].getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            SpannableStringBuilder spannableStringBuilder2 = e1 instanceof SpannableStringBuilder ? (SpannableStringBuilder) e1 : new SpannableStringBuilder(e1);
            int indexOf = e1.toString().indexOf("<STICKERSET>");
            if (indexOf >= 0) {
                TLRPC.TL_messages_stickerSet n0 = qu6.d0(this.T1).n0(this.x2, false);
                if (n0 == null || n0.documents.isEmpty()) {
                    document = null;
                } else {
                    document = n0.documents.get(0);
                    if (n0.set != null) {
                        int i = 0;
                        while (true) {
                            if (i >= n0.documents.size()) {
                                break;
                            }
                            if (n0.documents.get(i).id == n0.set.thumb_document_id) {
                                document = n0.documents.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                }
                if (document != null) {
                    spannableStringBuilder = new SpannableStringBuilder("x");
                    spannableStringBuilder.setSpan(new hm(document, this.J2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    if (n0 != null && n0.set != null) {
                        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) n0.set.title);
                    }
                } else {
                    spannableStringBuilder = new SpannableStringBuilder("xxxxxx");
                    spannableStringBuilder.setSpan(new gd6(hl.M(100.0f), this.J2[0]), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder2.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder);
                spannableStringBuilder2.setSpan(new b31(this, (byte) 9), indexOf, spannableStringBuilder.length() + indexOf, 33);
                this.J2[1].setOnLinkPressListener(new qo8(this, b2));
                v86[] v86VarArr2 = this.J2;
                if (document == null) {
                    v86VarArr2[0].setText(spannableStringBuilder2, (TextView.BufferType) null);
                } else if (v86VarArr2 != null) {
                    v86VarArr2[1].setText(spannableStringBuilder2);
                    if (this.J2[1].getVisibility() != 0) {
                        v86[] v86VarArr3 = this.J2;
                        if (z) {
                            v86VarArr3[1].setAlpha(0.0f);
                            this.J2[1].setVisibility(0);
                            ViewPropertyAnimator alpha = this.J2[1].animate().alpha(1.0f);
                            v43 v43Var = v43.f;
                            tn8.t(alpha, v43Var, 200L);
                            this.J2[0].animate().alpha(0.0f).setInterpolator(v43Var).setDuration(200L).withEndAction(new po8(this, b)).start();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new so8(this, b2));
                            ofFloat.setInterpolator(v43Var);
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                        } else {
                            v86VarArr3[1].setAlpha(1.0f);
                            this.J2[1].setVisibility(0);
                            this.J2[0].setAlpha(0.0f);
                            this.J2[0].setVisibility(8);
                        }
                    }
                }
            }
            this.K2.setText(hl.T2(xd6.M0(2131743862, null)));
        } else if (this.z2) {
            v86VarArr[0].setText(hl.T2(xd6.a0(null, null, 2131743863, wv2.m(0, user.first_name, user.last_name))));
            this.K2.setText(hl.T2(xd6.a0(null, null, 2131743862, wv2.m(0, user.first_name, user.last_name))));
        } else {
            hy4 hy4Var = this.V1;
            if (hy4Var == null) {
                TL_stars.StarGift starGift = this.W1;
                if (starGift != null) {
                    v86VarArr[0].setText(xd6.M0(2131750018, null));
                    this.J2[0].setTextSize(1, 20.0f);
                    boolean z2 = starGift.limited_per_user;
                    v86 v86Var = this.K2;
                    if (z2) {
                        v86Var.setText(hl.T2(xd6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                    } else {
                        v86Var.setText(hl.T2(xd6.M0(2131750022, null)));
                    }
                    this.K2.setTextSize(1, 14.0f);
                } else if (user == null) {
                    v86VarArr[0].setText(xd6.M0(2131743876, null));
                    this.K2.setText(hl.T2(xd6.M0(2131743874, null)));
                } else {
                    v86VarArr[0].setText(e1(xd6.a0(null, null, 2131743870, wv2.m(0, user.first_name, user.last_name))));
                    this.K2.setText(hl.T2(xd6.M0(2131743871, null)));
                }
            } else if (this.X1) {
                v86VarArr[0].setText(e1(xd6.a0(null, null, 2131743865, user != null ? user.first_name : "", xd6.G(hy4Var.d(), "GiftMonths", new Object[0]))));
                this.K2.setText(e1(xd6.a0(null, null, 2131743866, user != null ? user.first_name : "")));
            } else if (user == null || TextUtils.isEmpty(user.first_name) || user.id == 777000) {
                this.J2[0].setText(e1(xd6.a0(null, null, 2131743867, xd6.G(hy4Var.d(), "GiftMonths", new Object[0]))));
                this.K2.setText(hl.T2(xd6.M0(2131743869, null)));
            } else {
                this.J2[0].setText(e1(xd6.a0(null, null, 2131743868, user.first_name, xd6.G(hy4Var.d(), "GiftMonths", new Object[0]))));
                this.K2.setText(hl.T2(xd6.M0(2131743869, null)));
            }
        }
        try {
            v86 v86Var2 = this.J2[0];
            v86Var2.setText(bw3.m(v86Var2.getText(), this.J2[0].getPaint().getFontMetricsInt(), false, null, 0));
        } catch (Exception unused2) {
        }
    }

    public void g1() {
        int i = this.a2;
        int i2 = i + 1;
        this.a2 = i2;
        this.b2 = i;
        this.e2 = i2;
        int size = this.S1.size() + i2;
        this.f2 = size;
        this.a2 = size + 1;
        this.g2 = size;
        if (wec.h(this.T1).p() || this.V1 != null) {
            return;
        }
        int i3 = this.a2;
        this.a2 = i3 + 1;
        this.h2 = i3;
    }

    @Override // nx0
    public final boolean k0() {
        Drawable drawable;
        if (this.v2 == null) {
            return false;
        }
        byte b = 2;
        this.D2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B2 = 0.0f;
        byte b2 = 1;
        this.C2 = true;
        this.n2.invalidate();
        View view = this.v2;
        if (view instanceof xpa) {
            drawable = ((xpa) view).getRightDrawable();
        } else if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            ul ulVar = fc2Var.Da;
            fc2Var.r2();
            drawable = ulVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.v2;
        if (view2 instanceof fc2) {
            ((fc2) view2).r2();
        } else {
            view2.invalidate();
        }
        t94 t94Var = this.m2;
        if (t94Var != null) {
            t94Var.m(100L);
        }
        this.D2.addUpdateListener(new so8(this, b2));
        this.D2.addListener(new fh8(this, drawable, b));
        this.D2.setDuration(600L);
        this.D2.setInterpolator(v43.h);
        this.D2.start();
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(wec.t0).b(this, lq7.B0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(wec.t0).n(this, lq7.B0);
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        byte b = 1;
        lq7.e().k(lq7.j1, 4);
        if (this.E2) {
            hl.e3(new po8(this, b), 200L);
        }
    }

    @Override // nx0, ag0
    public final boolean t(Dialog dialog) {
        t94 t94Var = this.m2;
        if (t94Var != null) {
            t94Var.setDialogVisible(true);
        }
        this.l2.setPaused(true);
        dialog.setOnDismissListener(new oo8(this, (byte) 0));
        dialog.show();
        return true;
    }

    public void c1(View view) {
    }

    public void Z0(int i, View view) {
    }

    public wo8(e eVar, int i, TLRPC.User user, trb trbVar) {
        this(eVar, i, user, null, null, trbVar);
    }
}
