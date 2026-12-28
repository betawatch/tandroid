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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class xt8 extends d01 implements uv7 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public kd6[] I2;
    public kd6 J2;
    public final ArrayList R1;
    public int S1;
    public final qzc T1;
    public final o35 U1;
    public final TL_stars.StarGift V1;
    public boolean W1;
    public final mt8 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public final lo4 i2;
    public final ot8 j2;
    public wb k2;
    public yc4 l2;
    public oje m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public x7c w2;
    public TLRPC.TL_emojiStatusCollectible x2;
    public boolean y2;
    public final int[] z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt8(e eVar, int i, qzc qzcVar, o35 o35Var, TL_stars.StarGift starGift, wie wieVar) {
        super(eVar, false, false, wieVar);
        byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        D();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = qzcVar;
        this.S1 = i;
        this.U1 = o35Var;
        this.V1 = starGift;
        this.X1 = new mt8(getContext(), null);
        PremiumPreviewFragment.z0(i, arrayList);
        if (o35Var != null || b6f.h(i).p()) {
            this.F2.setVisibility(8);
        }
        ot8 ot8Var = new ot8(aje.uk, aje.vk, aje.wk, aje.xk, null);
        this.j2 = ot8Var;
        ot8Var.m = true;
        ot8Var.o = 1.0f;
        ot8Var.p = 0.0f;
        ot8Var.q = 0.0f;
        ot8Var.b = 0.0f;
        ot8Var.c = 0.0f;
        b1();
        this.m1.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        this.m1.setOnItemClickListener(new rt8(this, i, eVar, b));
        sy6.e0(i).r1();
        PremiumPreviewFragment.E0("profile");
        lo4 lo4Var = new lo4(getContext());
        this.i2 = lo4Var;
        this.c.addView(lo4Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, nqh.e(-1, yv7.V1, 87));
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 14);
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(2131743680, null);
    }

    @Override // d01
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.R1;
            if (i3 >= arrayList.size()) {
                this.Y1 = i4;
                this.c.getLocationOnScreen(this.z2);
                return;
            }
            gu8 gu8Var = (gu8) arrayList.get(i3);
            mt8 mt8Var = this.X1;
            mt8Var.a(gu8Var, false);
            mt8Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            ((gu8) arrayList.get(i3)).e = i4;
            i4 += mt8Var.getMeasuredHeight();
            i3++;
        }
    }

    @Override // d01
    public final void L0(zua zuaVar) {
        this.S1 = b6f.w0;
        ct8 ct8Var = new ct8(this.K0, getContext(), false);
        ct8Var.b(PremiumPreviewFragment.A0(this.S1, null), new fr8(this, (byte) 1), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        cke.h(aje.X6, this.K0, view);
        this.F2.addView(view, nqh.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        nm.Y3(view, true, 1.0f, true, false);
        if (b6f.h(this.S1).p() || (this instanceof mu8)) {
            return;
        }
        this.F2.addView(ct8Var, nqh.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        cke.h(aje.b5, this.K0, this.F2);
        zuaVar.addView(this.F2, nqh.e(-1, 68, 80));
    }

    @Override // dz0
    public final void S(Canvas canvas) {
        View view = this.v2;
        if (view != null) {
            view.setVisibility(this.B2 ? 4 : 0);
        }
        if (this.u2 == null || !this.B2) {
            return;
        }
        View view2 = this.v2;
        View view3 = view2 == null ? this.l2 : view2;
        if (view3 == view2) {
            view2.setVisibility(0);
        }
        canvas.save();
        float[] fArr = {this.p2, this.q2};
        this.u2.getMatrix().mapPoints(fArr);
        View view4 = this.u2;
        Drawable rightDrawable = view4 instanceof hua ? ((hua) view4).getRightDrawable() : view4 instanceof od2 ? ((od2) view4).Pa : null;
        if (rightDrawable == null) {
            canvas.restore();
            return;
        }
        int[] iArr = this.z2;
        float f = (-iArr[0]) + this.r2 + fArr[0];
        float f2 = (-iArr[1]) + this.s2 + fArr[1];
        if (nm.S1()) {
            ViewGroup view5 = this.n2.getParentLayout().getView();
            f += view5.getX() + view5.getPaddingLeft();
            f2 += view5.getY() + view5.getPaddingTop();
        }
        float intrinsicWidth = this.t2 * rightDrawable.getIntrinsicWidth();
        float measuredHeight = view3.getMeasuredHeight() * 0.8f;
        float f3 = measuredHeight / intrinsicWidth;
        float f4 = intrinsicWidth / measuredHeight;
        float measuredWidth = view3.getMeasuredWidth() / 2.0f;
        for (View view6 = view3; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
            measuredWidth += view6.getX();
        }
        float measuredHeight2 = (view3.getMeasuredHeight() / 2.0f) + ((View) view3.getParent().getParent()).getY() + ((View) view3.getParent()).getY() + view3.getY() + 0.0f;
        float V1 = nm.V1(f, measuredWidth, h63.h.getInterpolation(this.A2));
        float V12 = nm.V1(f2, measuredHeight2, this.A2);
        float f5 = this.t2;
        float f6 = this.A2;
        float f7 = (f3 * f6) + ((1.0f - f6) * f5);
        canvas.save();
        canvas.scale(f7, f7, V1, V12);
        int i = (int) V1;
        int i2 = (int) V12;
        rightDrawable.setBounds(mq1.z(2, i, rightDrawable), mq1.y(2, i2, rightDrawable), mq1.w(2, i, rightDrawable), mq1.j(2, i2, rightDrawable));
        rightDrawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
        rightDrawable.draw(canvas);
        rightDrawable.setAlpha(0);
        canvas.restore();
        float V13 = nm.V1(f4, 1.0f, this.A2);
        canvas.scale(V13, V13, V1, V12);
        g59.m(view3.getMeasuredHeight(), 2.0f, V12, V1 - (view3.getMeasuredWidth() / 2.0f), canvas);
        view3.draw(canvas);
        canvas.restore();
    }

    public void V0(oje ojeVar) {
        ojeVar.addView(this.v2, nqh.q(yv7.V1, yv7.V1, 1.0f, 17, 10, 10, 10, 10));
    }

    public int W0() {
        return 0;
    }

    public View Y0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Z0(String str) {
        Integer num = this.o2;
        return num == null ? nm.R2(str, aje.o6, this.K0, null, false) : nm.P2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder;
        kd6[] kd6VarArr = this.I2;
        if (kd6VarArr == null || this.J2 == null) {
            return;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.x2;
        byte b = 2;
        qzc qzcVar = this.T1;
        byte b2 = 0;
        if (tL_emojiStatusCollectible != null) {
            String str = tL_emojiStatusCollectible.title;
            int lastIndexOf = str.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str = str.substring(0, lastIndexOf);
            }
            this.I2[0].setText(nm.S2(ki6.a0(null, null, 2131743668, fj3.t(qzcVar), str), -1, 0, new st8(this, b2), null));
            this.J2.setText(nm.X2(ki6.M0(2131743666, null)));
        } else if (this.w2 != null) {
            CharSequence Z0 = Z0(ki6.a0(null, null, 2131743665, hx2.m(0, qzcVar.first_name, qzcVar.last_name), "<STICKERSET>"));
            try {
                Z0 = nz3.m(Z0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            SpannableStringBuilder spannableStringBuilder2 = Z0 instanceof SpannableStringBuilder ? (SpannableStringBuilder) Z0 : new SpannableStringBuilder(Z0);
            int indexOf = Z0.toString().indexOf("<STICKERSET>");
            if (indexOf >= 0) {
                TLRPC.TL_messages_stickerSet o0 = sy6.e0(this.S1).o0(this.w2, false);
                if (o0 == null || o0.documents.isEmpty()) {
                    document = null;
                } else {
                    document = o0.documents.get(0);
                    if (o0.set != null) {
                        int i = 0;
                        while (true) {
                            if (i >= o0.documents.size()) {
                                break;
                            }
                            if (o0.documents.get(i).id == o0.set.thumb_document_id) {
                                document = o0.documents.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                }
                if (document != null) {
                    spannableStringBuilder = new SpannableStringBuilder("x");
                    spannableStringBuilder.setSpan(new nn(document, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    if (o0 != null && o0.set != null) {
                        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) o0.set.title);
                    }
                } else {
                    spannableStringBuilder = new SpannableStringBuilder("xxxxxx");
                    spannableStringBuilder.setSpan(new th6(nm.M(100.0f), this.I2[0]), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder2.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder);
                spannableStringBuilder2.setSpan(new r41(this, (byte) 12), indexOf, spannableStringBuilder.length() + indexOf, 33);
                this.I2[1].setOnLinkPressListener(new tt8(this, b2));
                kd6[] kd6VarArr2 = this.I2;
                if (document == null) {
                    kd6VarArr2[0].setText(spannableStringBuilder2, (TextView.BufferType) null);
                } else if (kd6VarArr2 != null) {
                    kd6VarArr2[1].setText(spannableStringBuilder2);
                    if (this.I2[1].getVisibility() != 0) {
                        kd6[] kd6VarArr3 = this.I2;
                        if (z) {
                            kd6VarArr3[1].setAlpha(0.0f);
                            this.I2[1].setVisibility(0);
                            ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                            h63 h63Var = h63.f;
                            vs8.u(alpha, h63Var, 200L);
                            this.I2[0].animate().alpha(0.0f).setInterpolator(h63Var).setDuration(200L).withEndAction(new st8(this, b)).start();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new ut8(this, b2));
                            ofFloat.setInterpolator(h63Var);
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                        } else {
                            kd6VarArr3[1].setAlpha(1.0f);
                            this.I2[1].setVisibility(0);
                            this.I2[0].setAlpha(0.0f);
                            this.I2[0].setVisibility(8);
                        }
                    }
                }
            }
            this.J2.setText(nm.X2(ki6.M0(2131743666, null)));
        } else if (this.y2) {
            kd6VarArr[0].setText(nm.X2(ki6.a0(null, null, 2131743667, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
            this.J2.setText(nm.X2(ki6.a0(null, null, 2131743666, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
        } else {
            o35 o35Var = this.U1;
            if (o35Var == null) {
                TL_stars.StarGift starGift = this.V1;
                if (starGift != null) {
                    kd6VarArr[0].setText(ki6.M0(2131749945, null));
                    this.I2[0].setTextSize(1, 20.0f);
                    boolean z2 = starGift.limited_per_user;
                    kd6 kd6Var = this.J2;
                    if (z2) {
                        kd6Var.setText(nm.X2(ki6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                    } else {
                        kd6Var.setText(nm.X2(ki6.M0(2131749949, null)));
                    }
                    this.J2.setTextSize(1, 14.0f);
                } else if (qzcVar == null) {
                    kd6VarArr[0].setText(ki6.M0(2131743680, null));
                    this.J2.setText(nm.X2(ki6.M0(2131743678, null)));
                } else {
                    kd6VarArr[0].setText(Z0(ki6.a0(null, null, 2131743674, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
                    this.J2.setText(nm.X2(ki6.M0(2131743675, null)));
                }
            } else if (this.W1) {
                kd6VarArr[0].setText(Z0(ki6.a0(null, null, 2131743669, qzcVar != null ? qzcVar.first_name : "", ki6.G(o35Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(Z0(ki6.a0(null, null, 2131743670, qzcVar != null ? qzcVar.first_name : "")));
            } else if (qzcVar == null || TextUtils.isEmpty(qzcVar.first_name) || qzcVar.id == 777000) {
                this.I2[0].setText(Z0(ki6.a0(null, null, 2131743671, ki6.G(o35Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(nm.X2(ki6.M0(2131743673, null)));
            } else {
                this.I2[0].setText(Z0(ki6.a0(null, null, 2131743672, qzcVar.first_name, ki6.G(o35Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(nm.X2(ki6.M0(2131743673, null)));
            }
        }
        try {
            kd6 kd6Var2 = this.I2[0];
            kd6Var2.setText(nz3.m(kd6Var2.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
        } catch (Exception unused2) {
        }
    }

    public void b1() {
        int i = this.Z1;
        int i2 = i + 1;
        this.Z1 = i2;
        this.a2 = i;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
        if (b6f.h(this.S1).p() || this.U1 != null) {
            return;
        }
        int i3 = this.Z1;
        this.Z1 = i3 + 1;
        this.g2 = i3;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        x7c x7cVar;
        if (i == yv7.D0 && (x7cVar = this.w2) != null && x7cVar.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        yv7.e().k(yv7.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        lo4 lo4Var = this.i2;
        if (lo4Var.c) {
            lo4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override // dz0
    public final boolean g0() {
        Drawable drawable;
        if (this.u2 == null) {
            return false;
        }
        this.C2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A2 = 0.0f;
        byte b = 1;
        this.B2 = true;
        this.m2.invalidate();
        View view = this.u2;
        if (view instanceof hua) {
            drawable = ((hua) view).getRightDrawable();
        } else if (view instanceof od2) {
            od2 od2Var = (od2) view;
            an anVar = od2Var.Pa;
            od2Var.z2();
            drawable = anVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof od2) {
            ((od2) view2).z2();
        } else {
            view2.invalidate();
        }
        yc4 yc4Var = this.l2;
        if (yc4Var != null) {
            yc4Var.m(100L);
        }
        this.C2.addUpdateListener(new ut8(this, b));
        this.C2.addListener(new e98((Object) this, (Object) drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(h63.h);
        this.C2.start();
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(b6f.w0).b(this, yv7.D0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(b6f.w0).n(this, yv7.D0);
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        byte b = 1;
        yv7.e().k(yv7.l1, 4);
        if (this.D2) {
            nm.i3(new st8(this, b), 200L);
        }
    }

    @Override // dz0, zh0
    public final boolean t(Dialog dialog) {
        yc4 yc4Var = this.l2;
        byte b = 1;
        if (yc4Var != null) {
            yc4Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new ri8(this, b));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public xt8(e eVar, int i, qzc qzcVar, wie wieVar) {
        this(eVar, i, qzcVar, null, null, wieVar);
    }
}
