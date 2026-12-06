// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y20 extends ko {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(o3d o3dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = o3dVar;
    }

    @Override // ko
    public final void b(Object obj, float f) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                l30 l30Var = (l30) obj2;
                l30Var.G2 = f;
                tta titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f2 = 1.0f - f;
                titleTextView.setTranslationX(ul.M(-52.0f) * f2);
                backButton.setTranslationX(ul.M(-52.0f) * f2);
                t7 t7Var = l30Var.a2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    t7Var.getSearchContainer().setPadding(0, 0, ul.M(ul.Q1() ? 74.0f : 66.0f), 0);
                    t7Var.getSearchContainer().setTranslationX((ul.M(-52.0f) * f2) + ul.M(ul.Q1() ? 74.0f : 66.0f));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(ul.M(52.0f) * f2);
                    }
                }
                backButton.setScaleX(ul.T1(0.6f, 1.0f, f));
                backButton.setScaleY(ul.T1(0.6f, 1.0f, f));
                backButton.setAlpha(ul.T1(0.0f, 1.0f, f));
                l30Var.b.invalidate();
                break;
            case 1:
                gw1.Nd = f;
                gw1 gw1Var = (gw1) obj2;
                ColorMatrix colorMatrix = gw1Var.j7;
                colorMatrix.setSaturation(f);
                gw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 2:
                xy2 xy2Var = (xy2) obj2;
                xy2Var.i0 = f;
                xy2Var.invalidate();
                break;
            case 3:
                nj4 nj4Var = (nj4) obj2;
                nj4Var.y0 = f;
                int i = nj4Var.W;
                nvb nvbVar = nj4Var.a;
                nj4Var.V.setColor(qo2.f(f, svb.w0(i, nvbVar), svb.w0(nj4Var.e0, nvbVar)));
                xu xuVar = nj4Var.G;
                xuVar.m1();
                xuVar.invalidate();
                ((nj4) obj).invalidate();
                break;
            case 4:
                ((View) obj).setAlpha(f);
                ze8 ze8Var = ((PhotoViewer) obj2).D1;
                if (ze8Var != null) {
                    ze8Var.setVideoThumbFlashAlpha(f);
                    break;
                }
                break;
            case 5:
                o3d o3dVar = (o3d) obj2;
                o3dVar.y = f;
                o3dVar.invalidate();
                break;
            default:
                dcd dcdVar = (dcd) obj2;
                dcdVar.F = f;
                ccd ccdVar = dcdVar.M;
                if (ccdVar != null) {
                    ccdVar.b(f);
                }
                dcdVar.invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(((l30) obj2).G2);
            case 1:
                return Float.valueOf(gw1.Nd);
            case 2:
                return Float.valueOf(((xy2) obj2).i0);
            case 3:
                return Float.valueOf(((nj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                return Float.valueOf(((o3d) obj2).y);
            default:
                return Float.valueOf(((dcd) obj2).F);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(dcd dcdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = dcdVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(gw1 gw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = gw1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(l30 l30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = l30Var;
    }
}
