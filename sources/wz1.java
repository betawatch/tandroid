// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wz1 extends FrameLayout implements ka4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final wue b;
    public final vm0 c;
    public final en0 d;
    public final f17[] e;
    public final vz1[] f;
    public e61 h;
    public f61 n;
    public int r;

    public wz1(Context context, wue wueVar, vm0 vm0Var, en0 en0Var) {
        super(context);
        this.a = new String[]{rf6.M0(2131753906, null), rf6.M0(2131754810, null), rf6.M0(2131754837, null), rf6.M0(2131754785, null), rf6.M0(2131754799, null), rf6.M0(2131754773, null), rf6.M0(2131754774, null)};
        this.e = new f17[7];
        this.f = new vz1[7];
        this.r = 83;
        this.d = en0Var;
        this.c = vm0Var;
        this.b = wueVar;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            f17[] f17VarArr = this.e;
            if (i2 >= f17VarArr.length || f17VarArr[i2] == null) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                a();
            }
        }
    }

    public final void a() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            f17[] f17VarArr = this.e;
            if (i >= f17VarArr.length) {
                return;
            }
            f17 f17Var = f17VarArr[i];
            if (f17Var != null) {
                av1 av1Var = (av1) f17Var.b;
                float f2 = ((zn0) f17Var.c).e;
                float f3 = ((zn0) f17Var.d).e;
                av1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                av1Var.setAlpha(f2);
                av1Var.setScaleX(pm.V1(0.7f, 1.0f, f2));
                av1Var.setScaleY(pm.V1(0.7f, 1.0f, f2));
                if (i != 0) {
                    av1Var.setTranslationY(((1.0f - f2) * pm.M(80.0f)) - f);
                }
                f += (pm.M((f3 * 10.0f) + 10.0f) + pm.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final vz1 b(int i) {
        vz1[] vz1VarArr = this.f;
        if (vz1VarArr[i] == null) {
            vz1 vz1Var = new vz1();
            vz1Var.a = 0;
            vz1Var.b = false;
            vz1Var.c = true;
            vz1VarArr[i] = vz1Var;
        }
        return vz1VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        f17 f17Var = this.e[i];
        if (f17Var != null) {
            ((av1) f17Var.b).a(i2, z);
            ((zn0) f17Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        f17 f17Var = this.e[1];
        if (f17Var != null) {
            ((av1) f17Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        f17[] f17VarArr = this.e;
        f17 f17Var = f17VarArr[i];
        if (f17Var != null || z) {
            if (f17Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = t43.h;
                    j = 300;
                } else {
                    interpolator = jp.a;
                    j = 280;
                }
                zn0 zn0Var = new zn0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = t43.h;
                    j2 = 300;
                } else {
                    interpolator2 = jp.a;
                    j2 = 280;
                }
                zn0 zn0Var2 = new zn0(i6, this, interpolator2, j2, false);
                if (i == 0) {
                    i2 = 50;
                    i3 = 32;
                } else {
                    i2 = 56;
                    i3 = 48;
                }
                int i7 = i3;
                Context context = getContext();
                int i8 = s[i];
                wue wueVar = this.b;
                av1 av1Var = new av1(context, wueVar);
                zu1 d = zu1.d(context, this.d, this.c, wueVar, i8, i7);
                av1Var.b = d;
                av1Var.addView(d, g2i.e(i2, i2, 80));
                d.setIconPadding(pm.M(2.0f));
                u8i.b(av1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                av1Var.setPivotX(pm.M(f));
                av1Var.setPivotY(pm.M(f + 8.0f));
                av1Var.setVisibility(8);
                av1Var.setContentDescription(this.a[i]);
                av1Var.setOnClickListener(new lb(this, i, b));
                av1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: uz1
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        om1 om1Var;
                        boolean z3;
                        f61 f61Var = wz1.this.n;
                        if (f61Var == null) {
                            return false;
                        }
                        wu1 wu1Var = ((xl1) f61Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            om1Var = new om1(wu1Var, (byte) 2);
                            z3 = true;
                        } else if (b2 == 3) {
                            om1Var = new om1(wu1Var, (byte) 3);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            om1Var = new om1(wu1Var, (byte) 4);
                            z3 = 2;
                        }
                        Activity parentActivity = wu1Var.getParentActivity();
                        fo5 parentLayout = wu1Var.getParentLayout();
                        st1 st1Var = wu1Var.q1;
                        wue resourceProvider = wu1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(pm.M(200.0f));
                        c8Var.k(!z3 ? rf6.M0(2131745903, null) : z3 ? rf6.M0(2131745905, null) : rf6.M0(2131745904, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new sm3(om1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        xrf.b(view, st1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + pm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (pm.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(st1Var, 51, (int) width, (int) measuredHeight);
                        wu1Var.p9 = o8Var;
                        wu1Var.E6(wu1Var.C1, false);
                        wu1Var.p9.setOnDismissListener(new a7(wu1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    zu1 zu1Var = av1Var.b;
                    zu1Var.h = -1.0f;
                    zu1Var.a();
                }
                if (i == 1) {
                    av1Var.d = true;
                    my2 my2Var = av1Var.c;
                    if (my2Var != null) {
                        my2Var.setReverse(true);
                    }
                }
                addView(av1Var, g2i.e(i2, i2 + 8, this.r));
                f17VarArr[i] = new f17(av1Var, zn0Var, zn0Var2, false, (byte) 24);
                vz1 vz1Var = this.f[i];
                if (vz1Var != null) {
                    av1Var.a(vz1Var.a, false);
                    zn0Var.a(false, false);
                    zn0Var2.a(vz1Var.a > 0, false);
                    av1Var.c(vz1Var.b, false);
                    av1Var.b(vz1Var.c, false);
                }
                a();
            }
            ((zn0) f17VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(e61 e61Var) {
        this.h = e61Var;
    }

    public void setOnLongClickListener(f61 f61Var) {
        this.n = f61Var;
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
