// default package

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zy0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zy0(Object obj, byte b) {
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
                nz0 nz0Var = (nz0) obj;
                ss0 ss0Var = nz0Var.r0;
                ez0 ez0Var = nz0Var.x;
                ez0Var.setSwipeOffsetY(ez0Var.getHeight());
                nz0Var.f.setAlpha(1.0f);
                if (nz0Var.L0 != Float.MAX_VALUE) {
                    ez0Var.setSwipeOffsetAnimationDisallowed(true);
                    ez0Var.setOffsetY(nz0Var.L0);
                    ez0Var.setSwipeOffsetAnimationDisallowed(false);
                }
                nz0Var.H.l(true, true);
                pp ppVar = new pp((int[]) null);
                ppVar.d();
                if (nz0Var.K0 || nz0Var.p()) {
                    ez0Var.e(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()), false, new lu0(ppVar, (byte) 7));
                } else {
                    a8b a8bVar = new a8b((Object) ez0Var, (jt4) l52.f0, 0.0f);
                    b8b b8bVar = new b8b(0.0f);
                    b8bVar.a(0.75f);
                    b8bVar.b(500.0f);
                    a8bVar.m = b8bVar;
                    a8bVar.a(new yy0(ppVar, objArr == true ? 1 : 0));
                    a8bVar.h();
                }
                ez0Var.O = true;
                if (nz0Var.i0 && ss0Var != null) {
                    ss0Var.setAlpha(0.0f);
                    ss0Var.animate().alpha(1.0f).setDuration(220L).start();
                    break;
                }
                break;
            case 1:
                ((z61) obj).u0();
                break;
            default:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.J;
                View view2 = searchView.R;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.L.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a = aoe.a(searchView);
                    int dimensionPixelSize = searchView.j0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i9 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(a ? -i9 : paddingLeft - (i9 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    break;
                }
                break;
        }
    }
}
