// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class wq8 extends FrameLayout implements fpb, qb4 {
    public final p02 E;
    public Integer F;
    public final on0 a;
    public final on0 b;
    public final cyb c;
    public final a00 d;
    public vp8 e;
    public final ImageView f;
    public final ImageView h;
    public yva n;
    public final yi2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public wq8(Context context, int i, View.OnClickListener onClickListener, cyb cybVar) {
        super(context);
        float f;
        int i2;
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, false);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.c = cybVar;
        a00 a00Var = new a00(this, context, cybVar, (byte) 2);
        this.d = a00Var;
        final byte b = 1;
        a00Var.setAllowTextEntitiesIntersection(true);
        izb.X(a00Var, gyb.A6, cybVar);
        izb.G(a00Var, gyb.Rc, cybVar);
        izb.D(a00Var, gyb.B6, cybVar);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        a00Var.setBackground(null);
        a00Var.setImeOptions(a00Var.getImeOptions() | TLObject.FLAG_28);
        a00Var.setInputType(a00Var.getInputType() | TLObject.FLAG_14);
        a00Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = ki6.a0;
            addView(a00Var, l3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = gyb.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            izb.s(imageView, i4, cybVar, mode);
            addView(imageView, l3f.d(48, 48.0f, (ki6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = gyb.Ei;
            zv9 c0 = gyb.c0(gyb.u0(i5, cybVar), 1, -1);
            ezb M = izb.M(i5);
            imageView2.setBackground(c0);
            izb.j(imageView2, c0, null, M, cybVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            izb.s(imageView2, i4, cybVar, mode);
            imageView2.setContentDescription(ki6.M0(2131751557, null));
            boolean z2 = ki6.a0;
            addView(imageView2, l3f.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            yva yvaVar = new yva(context);
            this.n = yvaVar;
            yvaVar.setTextSize(13);
            this.n.setGravity((ki6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = ki6.a0;
            addView(view, l3f.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            yi2 yi2Var = new yi2(21, cybVar, context);
            this.r = yi2Var;
            yi2Var.b(-1, i4, gyb.e7);
            yi2Var.setContentDescription(ki6.M0(2131754791, null));
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(true, false);
            yi2Var.setAlpha(0.0f);
            yi2Var.setDrawBackgroundAsArc(8);
            addView(yi2Var, l3f.d(48, 48.0f, (ki6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            yi2Var.setOnClickListener(new View.OnClickListener(this) { // from class: vq8
                public final /* synthetic */ wq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    wq8 wq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (wq8Var.r.getTag() != null) {
                                wq8Var.i(wq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            wq8Var.k(wq8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = ki6.a0;
            addView(a00Var, l3f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            p02 p02Var = new p02(context);
            this.E = p02Var;
            izb.s(p02Var, gyb.g6, cybVar, PorterDuff.Mode.SRC_IN);
            p02Var.j(n02.e, false);
            int M2 = bm.M(9.5f);
            p02Var.setPadding(M2, M2, M2, M2);
            p02Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = ki6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(p02Var, l3f.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = gyb.Ei;
            zv9 c02 = gyb.c0(gyb.u0(i8, cybVar), 1, -1);
            ezb M3 = izb.M(i8);
            p02Var.setBackground(c02);
            izb.j(p02Var, c02, null, M3, cybVar);
            p02Var.setOnClickListener(new View.OnClickListener(this) { // from class: vq8
                public final /* synthetic */ wq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    wq8 wq8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (wq8Var.r.getTag() != null) {
                                wq8Var.i(wq8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            wq8Var.k(wq8Var);
                            break;
                    }
                }
            });
            p02Var.setContentDescription(ki6.M0(2131751155, null));
        }
    }

    @Override // fpb
    public final boolean a() {
        return false;
    }

    public final vp8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        vp8 vp8Var = new vp8(getContext(), 38);
        this.e = vp8Var;
        vp8Var.setFocusable(false);
        vp8 vp8Var2 = this.e;
        int i = gyb.Ei;
        cyb cybVar = this.c;
        izb.R(vp8Var2, gyb.c0(gyb.u0(i, cybVar), 1, -1), null, izb.M(i), cybVar);
        v9f.a(this.e);
        vp8 vp8Var3 = this.e;
        boolean z = ki6.a0;
        addView(vp8Var3, l3f.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        p02 p02Var = this.E;
        if (p02Var != null) {
            boolean z2 = ki6.a0;
            p02Var.setLayoutParams(l3f.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        a00 a00Var = this.d;
        if (a00Var != null) {
            float f = (ki6.a0 ? ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) a00Var.getLayoutParams()).leftMargin) / bm.p;
            int i2 = (p02Var != null ? 70 : 19) + 24;
            boolean z3 = ki6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            a00Var.setLayoutParams(l3f.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    @Override // fpb
    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        yva yvaVar = new yva(getContext());
        this.n = yvaVar;
        yvaVar.setTextSize(13);
        this.n.setGravity((ki6.a0 ? 3 : 5) | 48);
        yva yvaVar2 = this.n;
        boolean z = ki6.a0;
        addView(yvaVar2, l3f.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(wq8 wq8Var) {
        return false;
    }

    public yi2 getCheckBox() {
        return this.r;
    }

    @Override // fpb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // fpb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // fpb
    public Editable getEditText() {
        return this.d.getText();
    }

    public p02 getEmojiButton() {
        return this.E;
    }

    @Override // fpb
    public CharSequence getFieldText() {
        a00 a00Var = this.d;
        if (a00Var.length() > 0) {
            return a00Var.getText();
        }
        return null;
    }

    @Override // fpb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public yva getTextView2() {
        return this.n;
    }

    public void i(wq8 wq8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        yi2 yi2Var = this.r;
        if (z == (yi2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        yi2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            yi2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(yi2Var, (Property<yi2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        a00 a00Var = this.d;
        a00Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            a00Var.setSelection(a00Var.length());
        }
        a00Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yi2 yi2Var = this.r;
        if (yi2Var != null) {
            n(p(), false);
            yi2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = ki6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = bm.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = bm.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, gyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p02 p02Var;
        ImageView imageView;
        a00 a00Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            p02Var = this.E;
            imageView = this.f;
            a00Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != a00Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == p02Var) {
                    p02Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                    } else {
                        yva yvaVar = this.n;
                        if (childAt == yvaVar) {
                            yvaVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
                        } else {
                            yi2 yi2Var = this.r;
                            if (childAt == yi2Var) {
                                yi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams != null) {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(layoutParams.height, TLObject.FLAG_30));
                                } else {
                                    childAt.measure(i, i2);
                                }
                            }
                        }
                    }
                }
            }
            i3++;
        }
        a00Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - bm.M(this.F != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : p02Var != null ? uv7.Z1 : uv7.G1), TLObject.FLAG_30), 0);
        int measuredHeight = a00Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(bm.M(50.0f), a00Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        yva yvaVar2 = this.n;
        if (yvaVar2 == null || this.y) {
            return;
        }
        yvaVar2.setAlpha(measuredHeight >= bm.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // fpb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        cyb cybVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            izb.s(imageView, i, cybVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            izb.s(imageView2, i, cybVar, PorterDuff.Mode.MULTIPLY);
        }
        p02 p02Var = this.E;
        if (p02Var != null) {
            izb.s(p02Var, i, cybVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        yva yvaVar = this.n;
        if (yvaVar == null) {
            return;
        }
        yvaVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.F = Integer.valueOf(i);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        p02 p02Var;
        if (i == 0) {
            yi2 yi2Var = this.r;
            if (yi2Var != null) {
                CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                yi2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (p02Var = this.E) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        p02Var.setScaleX(f5);
        p02Var.setScaleY(f5);
        p02Var.setAlpha(f4);
        p02Var.setVisibility(f4 > 0.0f ? 0 : 8);
        yva yvaVar = this.n;
        if (yvaVar != null && this.f == null && yvaVar.getVisibility() == 0) {
            vp8 vp8Var = this.e;
            yva yvaVar2 = this.n;
            if (vp8Var != null) {
                yvaVar2.setTranslationY(bm.M(36.0f));
            } else {
                yvaVar2.setTranslationY(bm.M(26.0f) * f4);
            }
        }
    }

    public void j(boolean z) {
    }

    public void k(wq8 wq8Var) {
    }

    public void l(a00 a00Var) {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    public void h(a00 a00Var, ActionMode actionMode) {
    }
}
