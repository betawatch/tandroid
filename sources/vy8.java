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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class vy8 extends FrameLayout implements azb, ag4 {
    public final h22 H;
    public Integer I;
    public final bp0 a;
    public final bp0 b;
    public final krd c;
    public final e10 d;
    public ux8 e;
    public final ImageView f;
    public final ImageView h;
    public i5b n;
    public final wk2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public vy8(Context context, int i, View.OnClickListener onClickListener, krd krdVar) {
        super(context);
        float f;
        int i2;
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 380L, false);
        this.b = new bp0(1, this, d93Var, 380L, false);
        this.c = krdVar;
        e10 e10Var = new e10(this, context, krdVar, (byte) 2);
        this.d = e10Var;
        final byte b = 1;
        e10Var.setAllowTextEntitiesIntersection(true);
        qsd.X(e10Var, ord.A6, krdVar);
        qsd.G(e10Var, ord.Rc, krdVar);
        qsd.D(e10Var, ord.B6, krdVar);
        e10Var.setTextSize(1, 16.0f);
        e10Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        e10Var.setBackground(null);
        e10Var.setImeOptions(e10Var.getImeOptions() | TLObject.FLAG_28);
        e10Var.setInputType(e10Var.getInputType() | TLObject.FLAG_14);
        e10Var.setPadding(an.M(4.0f), an.M(10.0f), an.M(4.0f), an.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = qo6.a0;
            addView(e10Var, tzg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = ord.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.s(imageView, i4, krdVar, mode);
            addView(imageView, tzg.d(48, 48.0f, (qo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = ord.Ei;
            e4a d0 = ord.d0(ord.u0(i5, krdVar), 1, -1);
            msd M = qsd.M(i5);
            imageView2.setBackground(d0);
            qsd.j(imageView2, d0, null, M, krdVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            qsd.s(imageView2, i4, krdVar, mode);
            imageView2.setContentDescription(qo6.M0(2131751521, null));
            boolean z2 = qo6.a0;
            addView(imageView2, tzg.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            i5b i5bVar = new i5b(context);
            this.n = i5bVar;
            i5bVar.setTextSize(13);
            this.n.setGravity((qo6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = qo6.a0;
            addView(view, tzg.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.r = wk2Var;
            wk2Var.b(-1, i4, ord.e7);
            wk2Var.setContentDescription(qo6.M0(2131754791, null));
            wk2Var.setDrawUnchecked(true);
            wk2Var.a(true, false);
            wk2Var.setAlpha(0.0f);
            wk2Var.setDrawBackgroundAsArc(8);
            addView(wk2Var, tzg.d(48, 48.0f, (qo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            wk2Var.setOnClickListener(new View.OnClickListener(this) { // from class: uy8
                public final /* synthetic */ vy8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    vy8 vy8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (vy8Var.r.getTag() != null) {
                                vy8Var.i(vy8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            vy8Var.k(vy8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = qo6.a0;
            addView(e10Var, tzg.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            h22 h22Var = new h22(context);
            this.H = h22Var;
            qsd.s(h22Var, ord.g6, krdVar, PorterDuff.Mode.SRC_IN);
            h22Var.j(f22.e, false);
            int M2 = an.M(9.5f);
            h22Var.setPadding(M2, M2, M2, M2);
            h22Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = qo6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(h22Var, tzg.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = ord.Ei;
            e4a d02 = ord.d0(ord.u0(i8, krdVar), 1, -1);
            msd M3 = qsd.M(i8);
            h22Var.setBackground(d02);
            qsd.j(h22Var, d02, null, M3, krdVar);
            h22Var.setOnClickListener(new View.OnClickListener(this) { // from class: uy8
                public final /* synthetic */ vy8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    vy8 vy8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (vy8Var.r.getTag() != null) {
                                vy8Var.i(vy8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            vy8Var.k(vy8Var);
                            break;
                    }
                }
            });
            h22Var.setContentDescription(qo6.M0(2131751119, null));
        }
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        h22 h22Var;
        if (i == 0) {
            wk2 wk2Var = this.r;
            if (wk2Var != null) {
                CheckBoxBase checkBoxBase = wk2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                wk2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (h22Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        h22Var.setScaleX(f5);
        h22Var.setScaleY(f5);
        h22Var.setAlpha(f4);
        h22Var.setVisibility(f4 > 0.0f ? 0 : 8);
        i5b i5bVar = this.n;
        if (i5bVar != null && this.f == null && i5bVar.getVisibility() == 0) {
            ux8 ux8Var = this.e;
            i5b i5bVar2 = this.n;
            if (ux8Var != null) {
                i5bVar2.setTranslationY(an.M(36.0f));
            } else {
                i5bVar2.setTranslationY(an.M(26.0f) * f4);
            }
        }
    }

    @Override // azb
    public final boolean a() {
        return false;
    }

    public final ux8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ux8 ux8Var = new ux8(getContext(), 38);
        this.e = ux8Var;
        ux8Var.setFocusable(false);
        ux8 ux8Var2 = this.e;
        int i = ord.Ei;
        krd krdVar = this.c;
        qsd.R(ux8Var2, ord.d0(ord.u0(i, krdVar), 1, -1), null, qsd.M(i), krdVar);
        m6h.a(this.e);
        ux8 ux8Var3 = this.e;
        boolean z = qo6.a0;
        addView(ux8Var3, tzg.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        h22 h22Var = this.H;
        if (h22Var != null) {
            boolean z2 = qo6.a0;
            h22Var.setLayoutParams(tzg.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        e10 e10Var = this.d;
        if (e10Var != null) {
            float f = (qo6.a0 ? ((ViewGroup.MarginLayoutParams) e10Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) e10Var.getLayoutParams()).leftMargin) / an.p;
            int i2 = (h22Var != null ? 70 : 19) + 24;
            boolean z3 = qo6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            e10Var.setLayoutParams(tzg.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // azb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        i5b i5bVar = new i5b(getContext());
        this.n = i5bVar;
        i5bVar.setTextSize(13);
        this.n.setGravity((qo6.a0 ? 3 : 5) | 48);
        i5b i5bVar2 = this.n;
        boolean z = qo6.a0;
        addView(i5bVar2, tzg.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(vy8 vy8Var) {
        return false;
    }

    public wk2 getCheckBox() {
        return this.r;
    }

    @Override // azb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // azb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // azb
    public Editable getEditText() {
        return this.d.getText();
    }

    public h22 getEmojiButton() {
        return this.H;
    }

    @Override // azb
    public CharSequence getFieldText() {
        e10 e10Var = this.d;
        if (e10Var.length() > 0) {
            return e10Var.getText();
        }
        return null;
    }

    @Override // azb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public i5b getTextView2() {
        return this.n;
    }

    public void i(vy8 vy8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        wk2 wk2Var = this.r;
        if (z == (wk2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        wk2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            wk2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(wk2Var, (Property<wk2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
        this.x.setDuration(180L);
        this.x.start();
    }

    public final void o(CharSequence charSequence, String str, boolean z) {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setTag(null);
        }
        e10 e10Var = this.d;
        e10Var.setText(charSequence);
        if (!TextUtils.isEmpty(charSequence)) {
            e10Var.setSelection(e10Var.length());
        }
        e10Var.setHint(str);
        this.w = z;
        setWillNotDraw(!z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            n(p(), false);
            wk2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = qo6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = an.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        h22 h22Var;
        ImageView imageView;
        e10 e10Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            h22Var = this.H;
            imageView = this.f;
            e10Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != e10Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == h22Var) {
                    h22Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                    } else {
                        i5b i5bVar = this.n;
                        if (childAt == i5bVar) {
                            i5bVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30));
                        } else {
                            wk2 wk2Var = this.r;
                            if (childAt == wk2Var) {
                                wk2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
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
        e10Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - an.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : h22Var != null ? e38.Z1 : e38.G1), TLObject.FLAG_30), 0);
        int measuredHeight = e10Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(an.M(50.0f), e10Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        i5b i5bVar2 = this.n;
        if (i5bVar2 == null || this.y) {
            return;
        }
        i5bVar2.setAlpha(measuredHeight >= an.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // azb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        krd krdVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            qsd.s(imageView2, i, krdVar, PorterDuff.Mode.MULTIPLY);
        }
        h22 h22Var = this.H;
        if (h22Var != null) {
            qsd.s(h22Var, i, krdVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        i5b i5bVar = this.n;
        if (i5bVar == null) {
            return;
        }
        i5bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(vy8 vy8Var) {
    }

    public void l(e10 e10Var) {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }

    public void h(e10 e10Var, ActionMode actionMode) {
    }
}
