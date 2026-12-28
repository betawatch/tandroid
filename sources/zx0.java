// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zx0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                ny0 ny0Var = (ny0) obj;
                ur0 ur0Var = ny0Var.r0;
                ey0 ey0Var = ny0Var.x;
                ey0Var.setSwipeOffsetY(ey0Var.getHeight());
                ny0Var.f.setAlpha(1.0f);
                if (ny0Var.L0 != Float.MAX_VALUE) {
                    ey0Var.setSwipeOffsetAnimationDisallowed(true);
                    ey0Var.setOffsetY(ny0Var.L0);
                    ey0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                ny0Var.H.l(true, true);
                cp cpVar = new cp((int[]) null);
                cpVar.d();
                if (ny0Var.K0 || ny0Var.p()) {
                    ey0Var.e(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()), false, new nt0(cpVar, (byte) 7));
                } else {
                    xxa xxaVar = new xxa((Object) ey0Var, (mp4) o32.f0, 0.0f);
                    yxa yxaVar = new yxa(0.0f);
                    yxaVar.a(0.75f);
                    yxaVar.b(500.0f);
                    xxaVar.m = yxaVar;
                    xxaVar.a(new yx0(cpVar, objArr == true ? 1 : 0));
                    xxaVar.h();
                }
                ey0Var.O = true;
                if (ny0Var.i0 && ur0Var != null) {
                    ur0Var.setAlpha(0.0f);
                    ur0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((x51) obj).u0();
                break;
            case 2:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = dgf.a(searchView);
                    int dimensionPixelSize = searchView.j0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i9 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(a ? -i9 : paddingLeft - (i9 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    break;
                }
                break;
            case 3:
                ((daa) obj).W0();
                break;
            default:
                r7 r7Var = ((uqa) obj).e0;
                if (r7Var != null) {
                    r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
                    break;
                }
                break;
        }
    }
}
