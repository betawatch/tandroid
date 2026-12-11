// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBox;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x3d extends FrameLayout implements bwb {
    public final uc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final /* synthetic */ y3d s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3d(y3d y3dVar, Context context) {
        super(context);
        this.s = y3dVar;
        setWillNotDraw(false);
        uc0 uc0Var = new uc0((byte) 11, context, this);
        this.a = uc0Var;
        addView(uc0Var, b1f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_gallery_background);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(jwb.M0(false));
        addView(view, b1f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, R.drawable.round_check2);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(jwb.x0(null, jwb.i7, false), jwb.x0(null, jwb.k7, false));
        addView(checkBox, b1f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        TLRPC.PhotoSize photoSize;
        int W0;
        int W02;
        uc0 uc0Var;
        this.h = obj;
        uc0 uc0Var2 = this.a;
        uc0Var2.setVisibility(0);
        this.b.setVisibility(4);
        uc0Var2.setBackgroundDrawable(null);
        uc0Var2.getImageReceiver().p1 = null;
        uc0Var2.getImageReceiver().setAlpha(1.0f);
        uc0Var2.getImageReceiver().P(null);
        uc0Var2.getImageReceiver().W(null);
        this.e = obj == obj2;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = gf4.x(tL_wallPaper.document.thumbs, am.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(tL_wallPaper.document.thumbs, am.M(180.0f), false, null, false);
            photoSize = x2 != x ? x2 : null;
            long j = photoSize != null ? photoSize.size : tL_wallPaper.document.size;
            if (!tL_wallPaper.pattern) {
                TLRPC.Document document = tL_wallPaper.document;
                if (photoSize != null) {
                    uc0Var2.i(1, j, vs5.c(photoSize, document), vs5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                } else {
                    uc0Var2.i(1, j, vs5.b(document), vs5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                    return;
                }
            }
            TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
            if (wallPaperSettings.third_background_color != 0) {
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                xm7 xm7Var = new xm7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                if (tL_wallPaper.settings.intensity >= 0 || !jwb.I.o()) {
                    uc0Var2.setBackground(xm7Var);
                    if (Build.VERSION.SDK_INT >= 29) {
                        uc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    uc0Var2.getImageReceiver().W(xm7Var.h);
                }
                TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                W02 = xm7.f(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
            } else {
                uc0Var2.setBackgroundColor(jwb.Z0(wallPaperSettings.background_color));
                W02 = am.W0(tL_wallPaper.settings.background_color, false);
            }
            if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                uc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(am.W0(W02, false), PorterDuff.Mode.SRC_IN);
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            long j2 = j;
            if (photoSize != null) {
                vs5 c = vs5.c(photoSize, document2);
                vs5 c2 = vs5.c(x, tL_wallPaper.document);
                uc0Var = uc0Var2;
                uc0Var.i(1, j2, c, c2, tL_wallPaper, "180_180", null, "jpg");
            } else {
                vs5 c3 = vs5.c(x, document2);
                uc0Var = uc0Var2;
                uc0Var.i(1, j2, c3, null, tL_wallPaper, "180_180", null, "jpg");
            }
            uc0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
            return;
        }
        if (!(obj instanceof w4d)) {
            if (!(obj instanceof x4d)) {
                if (!(obj instanceof zt6)) {
                    this.e = false;
                    return;
                }
                zt6 zt6Var = (zt6) obj;
                TLRPC.Photo photo = zt6Var.K;
                if (photo == null) {
                    uc0Var2.p(zt6Var.D, "180_180", null);
                    return;
                }
                TLRPC.PhotoSize x3 = gf4.x(photo.sizes, am.M(100.0f), false, null, false);
                TLRPC.PhotoSize x4 = gf4.x(zt6Var.K.sizes, am.M(180.0f), false, null, false);
                photoSize = x4 != x3 ? x4 : null;
                uc0Var2.i(1, photoSize != null ? photoSize.size : 0, vs5.i(photoSize, zt6Var.K), vs5.i(x3, zt6Var.K), zt6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            x4d x4dVar = (x4d) obj;
            File file = x4dVar.e;
            if (file != null) {
                uc0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = x4dVar.d;
            if (file2 != null) {
                uc0Var2.p(file2.getAbsolutePath(), "180_180", null);
                return;
            } else if ("t".equals(x4dVar.a)) {
                uc0Var2.setImageDrawable(jwb.Y0(true));
                return;
            } else {
                uc0Var2.setImageResource(x4dVar.c);
                return;
            }
        }
        w4d w4dVar = (w4d) obj;
        int i = w4dVar.d;
        int i2 = w4dVar.c;
        int i3 = w4dVar.b;
        if (w4dVar.g == null && !"d".equals(w4dVar.a)) {
            uc0Var2.setImageBitmap(null);
            if (w4dVar.j) {
                uc0Var2.setBackground(new xm7(false, w4dVar.b, w4dVar.c, w4dVar.d, w4dVar.e));
                return;
            } else if (i2 != 0) {
                uc0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i3 | (-16777216), i2 | (-16777216)}));
                return;
            } else {
                uc0Var2.setBackgroundColor(i3 | (-16777216));
                return;
            }
        }
        if (i != 0) {
            xm7 xm7Var2 = new xm7(false, w4dVar.b, w4dVar.c, w4dVar.d, w4dVar.e);
            if (w4dVar.h >= 0.0f) {
                uc0Var2.setBackground(new xm7(false, w4dVar.b, w4dVar.c, w4dVar.d, w4dVar.e));
                if (Build.VERSION.SDK_INT >= 29) {
                    uc0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                }
            } else {
                uc0Var2.getImageReceiver().W(xm7Var2.h);
            }
            W0 = xm7.f(i3, i2, i, w4dVar.e);
        } else {
            uc0Var2.setBackground(new xm7(false, w4dVar.b, w4dVar.c, 0, 0));
            W0 = am.W0(i3, false);
        }
        int i4 = W0;
        if ("d".equals(w4dVar.a)) {
            Bitmap bitmap = w4dVar.l;
            if (bitmap == null) {
                bitmap = qob.d(R.raw.default_pattern, 100, ru7.J2, -16777216);
                w4dVar.l = bitmap;
            }
            uc0Var2.setImageBitmap(bitmap);
            uc0Var2.getImageReceiver().setAlpha(Math.abs(w4dVar.h));
            return;
        }
        TLRPC.PhotoSize x5 = gf4.x(w4dVar.g.document.thumbs, 100, false, null, false);
        uc0Var2.i(1, x5 != null ? x5.size : w4dVar.g.document.size, vs5.c(x5, w4dVar.g.document), null, w4dVar.g, "180_180", null, "jpg");
        uc0Var2.getImageReceiver().setAlpha(Math.abs(w4dVar.h));
        if (Build.VERSION.SDK_INT < 29 || i == 0) {
            uc0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(am.W0(i4, false), PorterDuff.Mode.SRC_IN);
        }
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f = null;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y3d y3dVar = this.s;
        if (!y3dVar.b || !this.c.y) {
            uc0 uc0Var = this.a;
            if (uc0Var.getImageReceiver().B() && uc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), y3dVar.s);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            int x0 = jwb.x0(null, jwb.i7, false);
            int x02 = jwb.x0(null, jwb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (x0 != this.n || x02 != this.r)) {
                this.n = x0;
                this.r = x02;
                checkBox.c(x0, x02);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
