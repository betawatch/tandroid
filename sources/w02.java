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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w02 extends FrameLayout implements sa4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final hvb b;
    public final am0 c;
    public final jm0 d;
    public final z17[] e;
    public final v02[] f;
    public v51 h;
    public w51 n;
    public int r;

    public w02(Context context, hvb hvbVar, am0 am0Var, jm0 jm0Var) {
        super(context);
        this.a = new String[]{ag6.M0(2131753938, null), ag6.M0(2131754810, null), ag6.M0(2131754837, null), ag6.M0(2131754785, null), ag6.M0(2131754799, null), ag6.M0(2131754773, null), ag6.M0(2131754774, null)};
        this.e = new z17[7];
        this.f = new v02[7];
        this.r = 83;
        this.d = jm0Var;
        this.c = am0Var;
        this.b = hvbVar;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            z17[] z17VarArr = this.e;
            if (i2 >= z17VarArr.length || z17VarArr[i2] == null) {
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
            z17[] z17VarArr = this.e;
            if (i >= z17VarArr.length) {
                return;
            }
            z17 z17Var = z17VarArr[i];
            if (z17Var != null) {
                ew1 ew1Var = (ew1) z17Var.b;
                float f2 = ((dn0) z17Var.c).e;
                float f3 = ((dn0) z17Var.d).e;
                ew1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                ew1Var.setAlpha(f2);
                ew1Var.setScaleX(pl.T1(0.7f, 1.0f, f2));
                ew1Var.setScaleY(pl.T1(0.7f, 1.0f, f2));
                if (i != 0) {
                    ew1Var.setTranslationY(((1.0f - f2) * pl.M(80.0f)) - f);
                }
                f += (pl.M((f3 * 10.0f) + 10.0f) + pl.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final v02 b(int i) {
        v02[] v02VarArr = this.f;
        if (v02VarArr[i] == null) {
            v02 v02Var = new v02();
            v02Var.a = 0;
            v02Var.b = false;
            v02Var.c = true;
            v02VarArr[i] = v02Var;
        }
        return v02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        z17 z17Var = this.e[i];
        if (z17Var != null) {
            ((ew1) z17Var.b).a(i2, z);
            ((dn0) z17Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        z17 z17Var = this.e[1];
        if (z17Var != null) {
            ((ew1) z17Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        z17[] z17VarArr = this.e;
        z17 z17Var = z17VarArr[i];
        if (z17Var != null || z) {
            if (z17Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = j63.h;
                    j = 300;
                } else {
                    interpolator = io.a;
                    j = 280;
                }
                dn0 dn0Var = new dn0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = j63.h;
                    j2 = 300;
                } else {
                    interpolator2 = io.a;
                    j2 = 280;
                }
                dn0 dn0Var2 = new dn0(i6, this, interpolator2, j2, false);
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
                hvb hvbVar = this.b;
                ew1 ew1Var = new ew1(context, hvbVar);
                dw1 d = dw1.d(context, this.d, this.c, hvbVar, i8, i7);
                ew1Var.b = d;
                ew1Var.addView(d, j0f.e(i2, i2, 80));
                d.setIconPadding(pl.M(2.0f));
                x6f.b(ew1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                ew1Var.setPivotX(pl.M(f));
                ew1Var.setPivotY(pl.M(f + 8.0f));
                ew1Var.setVisibility(8);
                ew1Var.setContentDescription(this.a[i]);
                ew1Var.setOnClickListener(new ib(this, i, b));
                ew1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: u02
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        hn1 hn1Var;
                        boolean z3;
                        w51 w51Var = w02.this.n;
                        if (w51Var == null) {
                            return false;
                        }
                        bw1 bw1Var = ((hm1) w51Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            hn1Var = new hn1(bw1Var, (byte) 1);
                            z3 = true;
                        } else if (b2 == 3) {
                            hn1Var = new hn1(bw1Var, (byte) 2);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            hn1Var = new hn1(bw1Var, (byte) 3);
                            z3 = 2;
                        }
                        Activity parentActivity = bw1Var.getParentActivity();
                        zo5 parentLayout = bw1Var.getParentLayout();
                        pu1 pu1Var = bw1Var.m1;
                        hvb resourceProvider = bw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pl.M(200.0f));
                        b8 b8Var = new b8(0, resourceProvider, parentActivity, true, true);
                        b8Var.setMinimumWidth(pl.M(200.0f));
                        b8Var.j(!z3 ? ag6.M0(2131746046, null) : z3 ? ag6.M0(2131746048, null) : ag6.M0(2131746047, null), R.drawable.msg_seen, null);
                        b8Var.setOnClickListener(new bn3(hn1Var, (byte) 7));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                        n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        n8Var.e = true;
                        n8Var.c = (short) 220;
                        n8Var.setOutsideTouchable(true);
                        n8Var.setClippingEnabled(true);
                        n8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        n8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                        n8Var.setInputMethodMode(2);
                        n8Var.setSoftInputMode(0);
                        n8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        pqc.b(view, pu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + pl.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (pl.Q1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        n8Var.showAtLocation(pu1Var, 51, (int) width, (int) measuredHeight);
                        bw1Var.i9 = n8Var;
                        bw1Var.x6(bw1Var.y1, false);
                        bw1Var.i9.setOnDismissListener(new y6(bw1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    dw1 dw1Var = ew1Var.b;
                    dw1Var.h = -1.0f;
                    dw1Var.a();
                }
                if (i == 1) {
                    ew1Var.d = true;
                    b03 b03Var = ew1Var.c;
                    if (b03Var != null) {
                        b03Var.setReverse(true);
                    }
                }
                addView(ew1Var, j0f.e(i2, i2 + 8, this.r));
                z17VarArr[i] = new z17(ew1Var, dn0Var, dn0Var2, false, (byte) 18);
                v02 v02Var = this.f[i];
                if (v02Var != null) {
                    ew1Var.a(v02Var.a, false);
                    dn0Var.a(false, false);
                    dn0Var2.a(v02Var.a > 0, false);
                    ew1Var.c(v02Var.b, false);
                    ew1Var.b(v02Var.c, false);
                }
                a();
            }
            ((dn0) z17VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(v51 v51Var) {
        this.h = v51Var;
    }

    public void setOnLongClickListener(w51 w51Var) {
        this.n = w51Var;
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
