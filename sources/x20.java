// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x20 extends a {
    public final /* synthetic */ byte H1;
    public final /* synthetic */ Object I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x20(byte b, Context context, Object obj) {
        super(context, null);
        this.H1 = b;
        this.I1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean C() {
        switch (this.H1) {
            case 2:
                sj3 sj3Var = ((bl3) this.I1).H3;
                return sj3Var != null && sj3Var.c();
            default:
                return super.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void D(boolean z) {
        switch (this.H1) {
            case 2:
                sj3 sj3Var = ((bl3) this.I1).H3;
                if (sj3Var != null && sj3Var.c() && getBackButton() != null) {
                    getBackButton().animate().alpha(z ? 1.0f : 0.0f).start();
                }
                super.D(z);
                break;
            default:
                super.D(z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void I(int i, boolean z) {
        ImageView imageView;
        switch (this.H1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.I1;
                super.I(i, z);
                if (!z) {
                    profileActivity.N5 = i;
                    profileActivity.Z3();
                    ImageView imageView2 = profileActivity.Y0;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.J0 && (imageView = this.e) != null) {
                    imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                    break;
                }
                break;
            default:
                super.I(i, z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean R(View view) {
        switch (this.H1) {
            case 2:
                return super.R(view) || view == ((bl3) this.I1).n0;
            default:
                return super.R(view);
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void S(View[] viewArr, boolean[] zArr) {
        switch (this.H1) {
            case 2:
                super.S(viewArr, zArr);
                ((bl3) this.I1).h.a(true, true);
                break;
            default:
                super.S(viewArr, zArr);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.H1) {
            case 2:
                bl3 bl3Var = (bl3) this.I1;
                nk3 nk3Var = bl3Var.Y;
                if (nk3Var == null || nk3Var.getAlpha() <= 0.0f || !bl3Var.b.f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.H1) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                ProfileActivity profileActivity = (ProfileActivity) this.I1;
                RectF rectF = ProfileActivity.e7;
                profileActivity.l4(false);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.H1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.I1;
                a46 a46Var = profileActivity.Y;
                Rect rect = profileActivity.M2;
                a46Var.getHitRect(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void p(boolean z) {
        switch (this.H1) {
            case 2:
                bl3 bl3Var = (bl3) this.I1;
                bl3Var.Y.r.getText().clear();
                if (z && bl3Var.Y.r.isFocused()) {
                    hm.t1(bl3Var.Y.r);
                }
                bl3Var.Y.r.clearFocus();
                bl3Var.Z.b(false);
                break;
            default:
                super.p(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.H1;
        Object obj = this.I1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((i30) obj).b.invalidate();
                break;
            case 1:
                o22 o22Var = (o22) obj;
                l12 l12Var = o22Var.A2;
                TextView textView = o22Var.g3;
                l12 l12Var2 = o22Var.u3;
                float alpha = getAlpha();
                super.setAlpha(f);
                if (alpha != f) {
                    if (textView != null) {
                        float f2 = 1.0f - f;
                        textView.setAlpha(f2);
                        textView.setVisibility(f2 > 0.0f ? 0 : 8);
                    }
                    o22Var.M0();
                    o22Var.b.invalidate();
                    if (l12Var != null && l12Var2 != null) {
                        Object tag = l12Var.getTag();
                        g22 g22Var = o22Var.v2;
                        if (tag != null) {
                            if (g22Var == null) {
                                float f3 = f == 0.0f ? 1.0f : 0.0f;
                                if (l12Var2.getAlpha() != f3) {
                                    l12Var2.setAlpha(f3);
                                    break;
                                }
                            }
                        } else {
                            if (g22Var == null || g22Var.M()) {
                                l12Var2.setAlpha(1.0f - f);
                                l12Var2.setTranslationY(hm.L(44.0f) * f);
                            }
                            l12Var.setTranslationY(hm.L(48.0f) * f);
                            break;
                        }
                    }
                }
                break;
            case 2:
            case 6:
            default:
                super.setAlpha(f);
                break;
            case 3:
                super.setAlpha(f);
                ((PhotoViewer) obj).f0.invalidate();
                break;
            case 4:
                super.setAlpha(f);
                ((gl8) obj).b.invalidate();
                break;
            case 5:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((jn8) obj).b.invalidate();
                    break;
                }
                break;
            case 7:
                super.setAlpha(f);
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                secretMediaViewer.r.setAlpha(f);
                secretMediaViewer.n.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        switch (this.H1) {
            case 5:
                super.setTag(obj);
                jn8 jn8Var = (jn8) this.I1;
                x20 x20Var = jn8Var.H1;
                if (x20Var != null && x20Var.getTag() != null) {
                    hm.l3(jn8Var, co2.h(brb.v0(brb.h5, jn8Var.J0)) > 0.699999988079071d);
                    break;
                } else {
                    e eVar = jn8Var.l1;
                    if (eVar != null) {
                        hm.l3(jn8Var, eVar.isLightStatusBar());
                        break;
                    }
                }
                break;
            default:
                super.setTag(obj);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.View
    public final void setTranslationY(float f) {
        View view;
        switch (this.H1) {
            case 2:
                if (f != getTranslationY() && (view = ((bl3) this.I1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.H1) {
            case 1:
                super.setVisibility(i);
                ((o22) this.I1).M0();
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void y() {
        switch (this.H1) {
            case 2:
                super.y();
                ((bl3) this.I1).h.a(false, true);
                break;
            default:
                super.y();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x20(kp7 kp7Var, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.H1 = b;
        this.I1 = kp7Var;
    }
}
