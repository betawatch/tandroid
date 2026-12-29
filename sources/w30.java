// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w30 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(pwf pwfVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = pwfVar;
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
                bwa titleTextView = aVar.getTitleTextView();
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
                sy2 sy2Var = (sy2) obj2;
                sy2Var.l0 = f;
                sy2Var.invalidate();
                break;
            case 3:
                cl4 cl4Var = (cl4) obj2;
                cl4Var.B0 = f;
                int i = cl4Var.c0;
                ule uleVar = cl4Var.a;
                cl4Var.b0.setColor(so2.f(f, yle.u0(i, uleVar), yle.u0(cl4Var.h0, uleVar)));
                ov ovVar = cl4Var.J;
                ovVar.n1();
                ovVar.invalidate();
                ((cl4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                li8 li8Var = ((PhotoViewer) obj2).G1;
                if (li8Var != null) {
                    li8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                pwf pwfVar = (pwf) obj2;
                pwfVar.H = f;
                pwfVar.invalidate();
                break;
            default:
                e5g e5gVar = (e5g) obj2;
                e5gVar.I = f;
                d5g d5gVar = e5gVar.P;
                if (d5gVar != null) {
                    d5gVar.b(f);
                }
                e5gVar.invalidate();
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
                return Float.valueOf(((sy2) obj2).l0);
            case 3:
                return Float.valueOf(((cl4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((pwf) obj2).H);
            default:
                return Float.valueOf(((e5g) obj2).I);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(e5g e5gVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = e5gVar;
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
