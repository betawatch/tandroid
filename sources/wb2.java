// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wb2 extends Drawable {
    public final boolean a;
    public View b;
    public int c = q28.d4;
    public final float d;
    public final gn e;
    public final lu7 f;
    public final TLRPC.WallPaper g;
    public boolean h;
    public boolean i;
    public final ArrayList j;

    public wb2(TLRPC.WallPaper wallPaper, boolean z, boolean z2) {
        TLRPC.WallPaperSettings wallPaperSettings;
        String j;
        TLRPC.WallPaperSettings wallPaperSettings2;
        gn gnVar = new gn(this, (byte) 2);
        this.e = gnVar;
        this.j = new ArrayList();
        gnVar.N0 = true;
        boolean z3 = wallPaper.pattern;
        this.g = wallPaper;
        this.a = z;
        if (z && ((wallPaper.document != null || wallPaper.uploadingImage != null) && !z3 && (wallPaperSettings2 = wallPaper.settings) != null)) {
            this.d = wallPaperSettings2.intensity / 100.0f;
        }
        if ((z3 || wallPaper.document == null) && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.background_color != 0) {
            lu7 lu7Var = new lu7();
            this.f = lu7Var;
            TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper.settings;
            lu7Var.q(true, wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            if (wallPaper.document != null) {
                a64.p(aee.w0, wallPaper.id, new ow1(this, wallPaper, (byte) 9), wallPaper);
                return;
            }
            return;
        }
        Point point = an.q;
        int min = Math.min(point.x, point.y);
        int max = Math.max(point.x, point.y);
        if (z2) {
            j = "150_150_wallpaper";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / an.p));
            sb.append("_");
            j = uwb.j(sb, (int) (max / an.p), "_wallpaper");
        }
        StringBuilder sb2 = new StringBuilder(j + wallPaper.id);
        sb2.append(e(wallPaper.settings));
        String sb3 = sb2.toString();
        Drawable b = b(wallPaper);
        String str = wallPaper.uploadingImage;
        if (str != null) {
            gnVar.c0(mz5.g(str), sb3, b, null, wallPaper, 1);
            return;
        }
        TLRPC.Document document = wallPaper.document;
        if (document != null) {
            gnVar.c0(mz5.b(document), sb3, b, null, wallPaper, 1);
        } else {
            gnVar.f0(b);
        }
    }

    public static BitmapDrawable a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, 20, 20);
        drawable.draw(canvas);
        return new BitmapDrawable(createBitmap);
    }

    public static Drawable b(TLRPC.WallPaper wallPaper) {
        BitmapDrawable a;
        Drawable drawable = wallPaper.thumbDrawable;
        if (drawable != null) {
            return drawable;
        }
        if (wallPaper.stripedThumb != null) {
            return new BitmapDrawable(wallPaper.stripedThumb);
        }
        if (wallPaper.pattern && wallPaper.settings == null) {
            return new ColorDrawable(-16777216);
        }
        if (wallPaper.document != null) {
            a = null;
            while (r2 < wallPaper.document.thumbs.size()) {
                if (wallPaper.document.thumbs.get(r2) instanceof TLRPC.TL_photoStrippedSize) {
                    a = new BitmapDrawable(lz5.B("b", wallPaper.document.thumbs.get(r2).bytes));
                }
                r2++;
            }
        } else {
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            if (wallPaperSettings == null || wallPaperSettings.intensity < 0) {
                a = a(new ColorDrawable(-16777216));
            } else if (wallPaperSettings.second_background_color == 0) {
                a = a(new ColorDrawable(fr2.p(wallPaper.settings.background_color, q28.d4)));
            } else {
                int i = wallPaperSettings.third_background_color;
                int i2 = wallPaperSettings.background_color;
                if (i == 0) {
                    a = a(new GradientDrawable(pg0.c(wallPaper.settings.rotation), new int[]{fr2.p(i2, q28.d4), fr2.p(wallPaper.settings.second_background_color, q28.d4)}));
                } else {
                    int p = fr2.p(i2, q28.d4);
                    int p2 = fr2.p(wallPaper.settings.second_background_color, q28.d4);
                    int p3 = fr2.p(wallPaper.settings.third_background_color, q28.d4);
                    int i3 = wallPaper.settings.fourth_background_color;
                    int p4 = i3 != 0 ? fr2.p(i3, q28.d4) : 0;
                    lu7 lu7Var = new lu7();
                    lu7Var.q(true, p, p2, p3, p4);
                    a = new BitmapDrawable(lu7Var.h);
                }
            }
        }
        wallPaper.thumbDrawable = a;
        return a;
    }

    public static wb2 d(Drawable drawable, TLRPC.WallPaper wallPaper, boolean z) {
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaperSettings wallPaperSettings2;
        if (drawable instanceof wb2) {
            wb2 wb2Var = (wb2) drawable;
            boolean z2 = wb2Var.a;
            TLRPC.WallPaper wallPaper2 = wb2Var.g;
            String str = wallPaper.uploadingImage;
            if (str == null ? !(wallPaper.id != wallPaper2.id || !TextUtils.equals(e(wallPaper.settings), e(wallPaper2.settings)) || (wallPaper.document != null && !wallPaper.pattern && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.intensity > 0 && z2 != z)) : !(!str.equals(wallPaper2.uploadingImage) || ((wallPaperSettings2 = wallPaper.settings) != null && wallPaper2.settings != null && wallPaperSettings2.intensity > 0 && z2 != z))) {
                return wb2Var;
            }
        }
        return new wb2(wallPaper, z, false);
    }

    public static String e(TLRPC.WallPaperSettings wallPaperSettings) {
        return wallPaperSettings == null ? "" : String.valueOf(Objects.hash(Boolean.valueOf(wallPaperSettings.blur), Boolean.valueOf(wallPaperSettings.motion), Integer.valueOf(wallPaperSettings.intensity), Integer.valueOf(wallPaperSettings.background_color), Integer.valueOf(wallPaperSettings.second_background_color), Integer.valueOf(wallPaperSettings.third_background_color), Integer.valueOf(wallPaperSettings.fourth_background_color)));
    }

    public final Drawable c(boolean z) {
        Drawable drawable;
        lu7 lu7Var = this.f;
        if (lu7Var != null) {
            return lu7Var;
        }
        gn gnVar = this.e;
        if (z && (drawable = gnVar.q0) != null) {
            return drawable;
        }
        Drawable drawable2 = gnVar.e0;
        return drawable2 != null ? drawable2 : gnVar.s() != null ? gnVar.s() : gnVar.q0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        lu7 lu7Var = this.f;
        if (lu7Var != null) {
            lu7Var.setBounds(getBounds());
            lu7Var.x = this.c;
            lu7Var.draw(canvas);
            return;
        }
        gn gnVar = this.e;
        boolean B = gnVar.B();
        float f = this.d;
        boolean z = true;
        if (B && gnVar.l1 == 1.0f) {
            if (!this.h) {
                this.h = true;
                gnVar.r1 = new PorterDuffColorFilter(fr2.p(-16777216, (int) (f * 255.0f)), PorterDuff.Mode.DARKEN);
            }
            z = false;
        }
        gnVar.i0(getBounds());
        gnVar.setAlpha(this.c / 255.0f);
        gnVar.g(canvas);
        if (!z || f == 0.0f) {
            return;
        }
        canvas.drawColor(fr2.p(-16777216, (int) (f * 255.0f)));
    }

    public final void f(View view) {
        ArrayList arrayList = this.j;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        int size = arrayList.size();
        gn gnVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            gnVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            gnVar.J();
        }
        lu7 lu7Var = this.f;
        if (lu7Var != null) {
            lu7Var.m();
        }
    }

    public final void g(View view) {
        ArrayList arrayList = this.j;
        arrayList.remove(view);
        int size = arrayList.size();
        gn gnVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            gnVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            gnVar.J();
        }
        lu7 lu7Var = this.f;
        if (lu7Var != null) {
            lu7Var.n();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.c != i) {
            this.c = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
