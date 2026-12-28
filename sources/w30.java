// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w30 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(vsf vsfVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = vsfVar;
    }

    @Override // ep
    public final void c(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                j40 j40Var = (j40) obj2;
                j40Var.J2 = f;
                hua titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(nm.M(-52.0f) * f2);
                backButton.setTranslationX(nm.M(-52.0f) * f2);
                r7 r7Var = j40Var.d2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    r7Var.getSearchContainer().setPadding(0, 0, nm.M(nm.S1() ? 74.0f : 66.0f), 0);
                    r7Var.getSearchContainer().setTranslationX((nm.M(-52.0f) * f2) + nm.M(nm.S1() ? 74.0f : 66.0f));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(nm.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(nm.V1(0.6f, 1.0f, f));
                backButton.setScaleY(nm.V1(0.6f, 1.0f, f));
                backButton.setAlpha(nm.V1(0.0f, 1.0f, f));
                j40Var.b.invalidate();
                break;
            case 1:
                yv1.Zd = f;
                yv1 yv1Var = (yv1) obj2;
                ColorMatrix colorMatrix = yv1Var.o7;
                colorMatrix.setSaturation(f);
                yv1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                qy2 qy2Var = (qy2) obj2;
                qy2Var.l0 = f;
                qy2Var.invalidate();
                break;
            case 3:
                bl4 bl4Var = (bl4) obj2;
                bl4Var.B0 = f;
                int i = bl4Var.c0;
                wie wieVar = bl4Var.a;
                bl4Var.b0.setColor(ro2.f(f, aje.u0(i, wieVar), aje.u0(bl4Var.h0, wieVar)));
                ov ovVar = bl4Var.J;
                ovVar.n1();
                ovVar.invalidate();
                ((bl4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                sg8 sg8Var = ((PhotoViewer) obj2).G1;
                if (sg8Var != null) {
                    sg8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                vsf vsfVar = (vsf) obj2;
                vsfVar.H = f;
                vsfVar.invalidate();
                break;
            default:
                k1g k1gVar = (k1g) obj2;
                k1gVar.I = f;
                j1g j1gVar = k1gVar.P;
                if (j1gVar != null) {
                    j1gVar.b(f);
                }
                k1gVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((j40) obj2).J2);
            case 1:
                return Float.valueOf(yv1.Zd);
            case 2:
                return Float.valueOf(((qy2) obj2).l0);
            case 3:
                return Float.valueOf(((bl4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((vsf) obj2).H);
            default:
                return Float.valueOf(((k1g) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(k1g k1gVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = k1gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(yv1 yv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = yv1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(j40 j40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = j40Var;
    }
}
