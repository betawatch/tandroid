// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y30 extends a {
    public final /* synthetic */ byte L1;
    public final /* synthetic */ Object M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y30(byte b, Context context, Object obj) {
        super(context, null);
        this.L1 = b;
        this.M1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void C() {
        switch (this.L1) {
            case 1:
                super.C();
                ((zm3) this.M1).h.a(false, true);
                break;
            default:
                super.C();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean F() {
        switch (this.L1) {
            case 1:
                tl3 tl3Var = ((zm3) this.M1).K3;
                return tl3Var != null && tl3Var.c();
            default:
                return super.F();
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void H(boolean z) {
        switch (this.L1) {
            case 1:
                tl3 tl3Var = ((zm3) this.M1).K3;
                if (tl3Var != null && tl3Var.c() && getBackButton() != null) {
                    getBackButton().animate().alpha(z ? 1.0f : 0.0f).start();
                }
                super.H(z);
                break;
            default:
                super.H(z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void J(String str) {
        switch (this.L1) {
            case 1:
                ((zm3) this.M1).c0.b(true);
                setSearchFieldText("");
                break;
            default:
                super.J(str);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void M(int i, boolean z) {
        ImageView imageView;
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                super.M(i, z);
                if (!z) {
                    profileActivity.T5 = i;
                    profileActivity.t4();
                    ImageView imageView2 = profileActivity.b1;
                    if (imageView2 != null) {
                        imageView2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
                    }
                }
                if (profileActivity.M0 && (imageView = this.e) != null) {
                    imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                    break;
                }
                break;
            default:
                super.M(i, z);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final boolean V(View view) {
        switch (this.L1) {
            case 1:
                return super.V(view) || view == ((zm3) this.M1).q0;
            default:
                return super.V(view);
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void W(View[] viewArr, boolean[] zArr) {
        switch (this.L1) {
            case 1:
                super.W(viewArr, zArr);
                ((zm3) this.M1).h.a(true, true);
                break;
            default:
                super.W(viewArr, zArr);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 1:
                zm3 zm3Var = (zm3) this.M1;
                mm3 mm3Var = zm3Var.b0;
                if (mm3Var == null || mm3Var.getAlpha() <= 0.0f || !zm3Var.b.f) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.ActionBar.a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.L1) {
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                RectF rectF = ProfileActivity.o7;
                profileActivity.F4(false);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.M1;
                sx5 sx5Var = profileActivity.b0;
                Rect rect = profileActivity.P2;
                sx5Var.getHitRect(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.L1;
        Object obj = this.M1;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((j40) obj).b.invalidate();
                break;
            case 1:
            case 6:
            default:
                super.setAlpha(f);
                break;
            case 2:
                super.setAlpha(f);
                ((zf8) obj).b.invalidate();
                break;
            case 3:
                super.setAlpha(f);
                ((PhotoViewer) obj).i0.invalidate();
                break;
            case 4:
                super.setAlpha(f);
                ((ir8) obj).b.invalidate();
                break;
            case 5:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((lt8) obj).b.invalidate();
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

    @Override // org.telegram.ui.ActionBar.a
    public final void setSearchFieldText(String str) {
        switch (this.L1) {
            case 1:
                zm3 zm3Var = (zm3) this.M1;
                zm3Var.b0.r.setText(str);
                l7 l7Var = zm3Var.b0.r;
                l7Var.setSelection(l7Var.length());
                break;
            default:
                super.setSearchFieldText(str);
                break;
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        switch (this.L1) {
            case 5:
                super.setTag(obj);
                lt8 lt8Var = (lt8) this.M1;
                y30 y30Var = lt8Var.G1;
                if (y30Var != null && y30Var.getTag() != null) {
                    nm.q3(lt8Var, ro2.h(aje.u0(aje.b5, lt8Var.K0)) > 0.699999988079071d);
                    break;
                } else {
                    e eVar = lt8Var.k1;
                    if (eVar != null) {
                        nm.q3(lt8Var, eVar.isLightStatusBar());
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
        switch (this.L1) {
            case 1:
                if (f != getTranslationY() && (view = ((zm3) this.M1).fragmentView) != null) {
                    view.invalidate();
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a
    public final void t(boolean z) {
        switch (this.L1) {
            case 1:
                zm3 zm3Var = (zm3) this.M1;
                zm3Var.b0.r.getText().clear();
                if (z && zm3Var.b0.r.isFocused()) {
                    nm.x1(zm3Var.b0.r);
                }
                zm3Var.b0.r.clearFocus();
                zm3Var.c0.b(false);
                break;
            default:
                super.t(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y30(uv7 uv7Var, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.L1 = b;
        this.M1 = uv7Var;
    }
}
