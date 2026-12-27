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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vx8 extends FrameLayout implements txb, zf4 {
    public final g22 H;
    public Integer I;
    public final bp0 a;
    public final bp0 b;
    public final bqd c;
    public final e10 d;
    public uw8 e;
    public final ImageView f;
    public final ImageView h;
    public j4b n;
    public final vk2 r;
    public boolean s;
    public boolean w;
    public AnimatorSet x;
    public boolean y;

    public vx8(Context context, int i, View.OnClickListener onClickListener, bqd bqdVar) {
        super(context);
        float f;
        int i2;
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 380L, false);
        this.b = new bp0(1, this, c93Var, 380L, false);
        this.c = bqdVar;
        e10 e10Var = new e10(this, context, bqdVar, (byte) 2);
        this.d = e10Var;
        final byte b = 1;
        e10Var.setAllowTextEntitiesIntersection(true);
        hrd.X(e10Var, fqd.A6, bqdVar);
        hrd.G(e10Var, fqd.Rc, bqdVar);
        hrd.D(e10Var, fqd.B6, bqdVar);
        e10Var.setTextSize(1, 16.0f);
        e10Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        e10Var.setBackground(null);
        e10Var.setImeOptions(e10Var.getImeOptions() | TLObject.FLAG_28);
        e10Var.setInputType(e10Var.getInputType() | TLObject.FLAG_14);
        e10Var.setPadding(an.M(4.0f), an.M(10.0f), an.M(4.0f), an.M(11.0f));
        final byte b2 = 0;
        if (onClickListener != null) {
            int i3 = i == 1 ? 92 : 58;
            boolean z = oo6.a0;
            addView(e10Var, hyg.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? i3 : 54.0f, 0.0f, !z ? i3 : 54.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            imageView.setImageResource(R.drawable.menu_poll_order_24);
            int i4 = fqd.g6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hrd.s(imageView, i4, bqdVar, mode);
            addView(imageView, hyg.d(48, 48.0f, (oo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            this.f = imageView2;
            imageView2.setFocusable(false);
            imageView2.setScaleType(scaleType);
            int i5 = fqd.Ei;
            f3a d0 = fqd.d0(fqd.u0(i5, bqdVar), 1, -1);
            drd M = hrd.M(i5);
            imageView2.setBackground(d0);
            hrd.j(imageView2, d0, null, M, bqdVar);
            imageView2.setImageResource(R.drawable.poll_remove);
            imageView2.setOnClickListener(onClickListener);
            hrd.s(imageView2, i4, bqdVar, mode);
            imageView2.setContentDescription(oo6.M0(2131751521, null));
            boolean z2 = oo6.a0;
            addView(imageView2, hyg.d(48, 50.0f, (z2 ? 3 : 5) | 48, z2 ? 3.0f : 0.0f, 0.0f, z2 ? 0.0f : 3.0f, 0.0f));
            j4b j4bVar = new j4b(context);
            this.n = j4bVar;
            j4bVar.setTextSize(13);
            this.n.setGravity((oo6.a0 ? 3 : 5) | 48);
            View view = this.n;
            boolean z3 = oo6.a0;
            addView(view, hyg.d(48, 24.0f, (z3 ? 3 : 5) | 48, z3 ? 20.0f : 0.0f, 43.0f, z3 ? 0.0f : 20.0f, 0.0f));
            vk2 vk2Var = new vk2(21, bqdVar, context);
            this.r = vk2Var;
            vk2Var.b(-1, i4, fqd.e7);
            vk2Var.setContentDescription(oo6.M0(2131754791, null));
            vk2Var.setDrawUnchecked(true);
            vk2Var.a(true, false);
            vk2Var.setAlpha(0.0f);
            vk2Var.setDrawBackgroundAsArc(8);
            addView(vk2Var, hyg.d(48, 48.0f, (oo6.a0 ? 5 : 3) | 48, 6.0f, 2.0f, 6.0f, 0.0f));
            vk2Var.setOnClickListener(new View.OnClickListener(this) { // from class: ux8
                public final /* synthetic */ vx8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    vx8 vx8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (vx8Var.r.getTag() != null) {
                                vx8Var.i(vx8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            vx8Var.k(vx8Var);
                            break;
                    }
                }
            });
        } else {
            int i6 = i == 1 ? 70 : 19;
            boolean z4 = oo6.a0;
            addView(e10Var, hyg.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i6 : 19.0f, 0.0f, z4 ? 19.0f : i6, 0.0f));
        }
        if (i == 1) {
            g22 g22Var = new g22(context);
            this.H = g22Var;
            hrd.s(g22Var, fqd.g6, bqdVar, PorterDuff.Mode.SRC_IN);
            g22Var.j(e22.e, false);
            int M2 = an.M(9.5f);
            g22Var.setPadding(M2, M2, M2, M2);
            g22Var.setVisibility(8);
            int i7 = this.f == null ? 3 : 38;
            boolean z5 = oo6.a0;
            if (z5) {
                f = i7;
                i2 = 3;
            } else {
                f = 0.0f;
                i2 = 5;
            }
            addView(g22Var, hyg.d(48, 48.0f, i2, f, 0.0f, z5 ? 0.0f : i7, 0.0f));
            int i8 = fqd.Ei;
            f3a d02 = fqd.d0(fqd.u0(i8, bqdVar), 1, -1);
            drd M3 = hrd.M(i8);
            g22Var.setBackground(d02);
            hrd.j(g22Var, d02, null, M3, bqdVar);
            g22Var.setOnClickListener(new View.OnClickListener(this) { // from class: ux8
                public final /* synthetic */ vx8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    vx8 vx8Var = this.b;
                    switch (b3) {
                        case 0:
                            if (vx8Var.r.getTag() != null) {
                                vx8Var.i(vx8Var, !r2.a.q);
                                break;
                            }
                            break;
                        default:
                            vx8Var.k(vx8Var);
                            break;
                    }
                }
            });
            g22Var.setContentDescription(oo6.M0(2131751119, null));
        }
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        g22 g22Var;
        if (i == 0) {
            vk2 vk2Var = this.r;
            if (vk2Var != null) {
                CheckBoxBase checkBoxBase = vk2Var.getCheckBoxBase();
                float f3 = this.a.e;
                if (checkBoxBase.w != f3) {
                    checkBoxBase.w = f3;
                    checkBoxBase.b();
                }
                vk2Var.invalidate();
                return;
            }
            return;
        }
        if (i != 1 || (g22Var = this.H) == null) {
            return;
        }
        float f4 = this.b.e;
        float f5 = 0.85f * f4;
        g22Var.setScaleX(f5);
        g22Var.setScaleY(f5);
        g22Var.setAlpha(f4);
        g22Var.setVisibility(f4 > 0.0f ? 0 : 8);
        j4b j4bVar = this.n;
        if (j4bVar != null && this.f == null && j4bVar.getVisibility() == 0) {
            uw8 uw8Var = this.e;
            j4b j4bVar2 = this.n;
            if (uw8Var != null) {
                j4bVar2.setTranslationY(an.M(36.0f));
            } else {
                j4bVar2.setTranslationY(an.M(26.0f) * f4);
            }
        }
    }

    @Override // txb
    public final boolean a() {
        return false;
    }

    public final uw8 b() {
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        uw8 uw8Var = new uw8(getContext(), 38);
        this.e = uw8Var;
        uw8Var.setFocusable(false);
        uw8 uw8Var2 = this.e;
        int i = fqd.Ei;
        bqd bqdVar = this.c;
        hrd.R(uw8Var2, fqd.d0(fqd.u0(i, bqdVar), 1, -1), null, hrd.M(i), bqdVar);
        y4h.a(this.e);
        uw8 uw8Var3 = this.e;
        boolean z = oo6.a0;
        addView(uw8Var3, hyg.d(48, 50.0f, (z ? 3 : 5) | 48, z ? 4.0f : 0.0f, 0.0f, z ? 0.0f : 4.0f, 0.0f));
        g22 g22Var = this.H;
        if (g22Var != null) {
            boolean z2 = oo6.a0;
            g22Var.setLayoutParams(hyg.d(48, 48.0f, (z2 ? 3 : 5) | 48, z2 ? 44.0f : 0.0f, 1.0f, z2 ? 0.0f : 44.0f, 0.0f));
        }
        e10 e10Var = this.d;
        if (e10Var != null) {
            float f = (oo6.a0 ? ((ViewGroup.MarginLayoutParams) e10Var.getLayoutParams()).rightMargin : ((ViewGroup.MarginLayoutParams) e10Var.getLayoutParams()).leftMargin) / an.p;
            int i2 = (g22Var != null ? 70 : 19) + 24;
            boolean z3 = oo6.a0;
            int i3 = (z3 ? 5 : 3) | 16;
            float f2 = z3 ? i2 : f;
            if (!z3) {
                f = i2;
            }
            e10Var.setLayoutParams(hyg.d(-1, -2.0f, i3, f2, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    @Override // txb
    public final void c(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void d(TextWatcher textWatcher) {
        this.d.addTextChangedListener(textWatcher);
    }

    public final void e() {
        this.y = true;
        j4b j4bVar = new j4b(getContext());
        this.n = j4bVar;
        j4bVar.setTextSize(13);
        this.n.setGravity((oo6.a0 ? 3 : 5) | 48);
        j4b j4bVar2 = this.n;
        boolean z = oo6.a0;
        addView(j4bVar2, hyg.d(48, 24.0f, (z ? 3 : 5) | 48, z ? 20.0f : 0.0f, 17.0f, z ? 0.0f : 20.0f, 0.0f));
    }

    public boolean f() {
        return true;
    }

    public boolean g(vx8 vx8Var) {
        return false;
    }

    public vk2 getCheckBox() {
        return this.r;
    }

    @Override // txb
    public EditTextBoldCursor getEditField() {
        return this.d;
    }

    @Override // txb
    public float getEditFieldBottomOffset() {
        return 0.0f;
    }

    @Override // txb
    public Editable getEditText() {
        return this.d.getText();
    }

    public g22 getEmojiButton() {
        return this.H;
    }

    @Override // txb
    public CharSequence getFieldText() {
        e10 e10Var = this.d;
        if (e10Var.length() > 0) {
            return e10Var.getText();
        }
        return null;
    }

    @Override // txb
    public e getParentFragment() {
        return null;
    }

    public String getText() {
        return this.d.getText().toString();
    }

    public EditTextBoldCursor getTextView() {
        return this.d;
    }

    public j4b getTextView2() {
        return this.n;
    }

    public void i(vx8 vx8Var, boolean z) {
        this.r.a(z, true);
    }

    public boolean m(ArrayList arrayList) {
        return false;
    }

    public final void n(boolean z, boolean z2) {
        vk2 vk2Var = this.r;
        if (z == (vk2Var.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        vk2Var.setTag(z ? 1 : null);
        ImageView imageView = this.h;
        if (!z2) {
            vk2Var.setAlpha(z ? 1.0f : 0.0f);
            imageView.setAlpha(z ? 0.0f : 1.0f);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(vk2Var, (Property<vk2, Float>) property, fArr), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, z ? 0.0f : 1.0f));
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
        vk2 vk2Var = this.r;
        if (vk2Var != null) {
            n(p(), false);
            vk2Var.a(g(this), false);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.w && f()) {
            boolean z = oo6.a0;
            ImageView imageView = this.h;
            if (z) {
                M = 0.0f;
            } else {
                M = an.M(imageView != null ? 58.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (oo6.a0) {
                i = an.M(imageView != null ? 58.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        g22 g22Var;
        ImageView imageView;
        e10 e10Var;
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        while (true) {
            int childCount = getChildCount();
            g22Var = this.H;
            imageView = this.f;
            e10Var = this.d;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (childAt != e10Var) {
                if (childAt == imageView) {
                    imageView.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                } else if (childAt == g22Var) {
                    g22Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                } else {
                    ImageView imageView2 = this.h;
                    if (childAt == imageView2) {
                        imageView2.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
                    } else {
                        j4b j4bVar = this.n;
                        if (childAt == j4bVar) {
                            j4bVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30));
                        } else {
                            vk2 vk2Var = this.r;
                            if (childAt == vk2Var) {
                                vk2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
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
        e10Var.measure(View.MeasureSpec.makeMeasureSpec(((size - getPaddingLeft()) - getPaddingRight()) - an.M(this.I != null ? r9.intValue() : this.n == null ? 42 : imageView == null ? 70 : g22Var != null ? q28.Z1 : q28.G1), TLObject.FLAG_30), 0);
        int measuredHeight = e10Var.getMeasuredHeight();
        setMeasuredDimension(size, Math.max(an.M(50.0f), e10Var.getMeasuredHeight()) + (this.w ? 1 : 0));
        j4b j4bVar2 = this.n;
        if (j4bVar2 == null || this.y) {
            return;
        }
        j4bVar2.setAlpha(measuredHeight >= an.M(52.0f) ? 1.0f : 0.0f);
    }

    public boolean p() {
        return false;
    }

    public void setEmojiButtonVisibility(boolean z) {
        this.b.a(z, true);
    }

    @Override // txb
    public void setFieldText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setIconsColor(int i) {
        bqd bqdVar = this.c;
        ImageView imageView = this.h;
        if (imageView != null) {
            hrd.s(imageView, i, bqdVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            hrd.s(imageView2, i, bqdVar, PorterDuff.Mode.MULTIPLY);
        }
        g22 g22Var = this.H;
        if (g22Var != null) {
            hrd.s(g22Var, i, bqdVar, PorterDuff.Mode.SRC_IN);
        }
    }

    public void setShowNextButton(boolean z) {
        this.s = z;
    }

    public void setText2(String str) {
        j4b j4bVar = this.n;
        if (j4bVar == null) {
            return;
        }
        j4bVar.k(str);
    }

    public void setTextColor(int i) {
        this.d.setTextColor(i);
    }

    public void setTextRight(int i) {
        this.I = Integer.valueOf(i);
    }

    public void j(boolean z) {
    }

    public void k(vx8 vx8Var) {
    }

    public void l(e10 e10Var) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    public void h(e10 e10Var, ActionMode actionMode) {
    }
}
