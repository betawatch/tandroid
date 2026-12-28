// default package

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.media.AudioDescriptor;
import android.media.MediaDrm;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Comparator$-CC;
import j$.util.Comparator$-EL;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import org.telegram.utils.twidget.y;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vz {
    public static float a = -1.0f;
    public static RenderEffect b;

    public static void A(qq qqVar, uo8 uo8Var) {
        LogSessionId logSessionId;
        LogSessionId a2 = uo8Var.a();
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (a2.equals(logSessionId)) {
            return;
        }
        ((MediaFormat) qqVar.b).setString("log-session-id", a2.getStringId());
    }

    public static void B(MediaFormat mediaFormat, LogSessionId logSessionId) {
        LogSessionId logSessionId2;
        logSessionId2 = LogSessionId.LOG_SESSION_ID_NONE;
        if (logSessionId.equals(logSessionId2)) {
            return;
        }
        mediaFormat.setString("log-session-id", logSessionId.getStringId());
    }

    public static void C(v37 v37Var, ComponentName componentName) {
        try {
            MediaSession mediaSession = ((l37) v37Var.b).a;
            mediaSession.getClass();
            mediaSession.setMediaButtonBroadcastReceiver(componentName);
        } catch (IllegalArgumentException e) {
            if (!Build.MANUFACTURER.equals("motorola")) {
                throw e;
            }
            cdg.e("MediaSessionLegacyStub", "caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e);
        }
    }

    public static ColorFilter D(int i) {
        BlendMode blendMode;
        aw1.j();
        blendMode = BlendMode.SRC_IN;
        return new BlendModeColorFilter(i, blendMode);
    }

    public static void a(y yVar, gwa gwaVar, rxf rxfVar, int i, un2 un2Var, RectF rectF, float[] fArr, nyf nyfVar, float f) {
        Path path;
        RenderEffect k = k(un2Var, f, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        if (k == null || !((Matrix) gwaVar.f).invert(matrix) || rectF.isEmpty()) {
            return;
        }
        if (yVar.q(gwaVar, new RectF(rectF), y.k(un2Var, new RectF(rectF)))) {
            int floor = (int) Math.floor(r3.left * f);
            int floor2 = (int) Math.floor(r3.top * f);
            int ceil = (int) Math.ceil(r3.right * f);
            int ceil2 = (int) Math.ceil(r3.bottom * f);
            if (yVar.p((ceil2 - floor2) * (ceil - floor))) {
                yVar.w++;
                RenderNode renderNode = new RenderNode("widget-backdrop");
                renderNode.setPosition(floor, floor2, ceil, ceil2);
                RecordingCanvas beginRecording = renderNode.beginRecording();
                beginRecording.translate(-floor, -floor2);
                beginRecording.scale(f, f);
                beginRecording.concat(matrix);
                yVar.f(beginRecording, rxfVar, i, nyfVar, f, false);
                renderNode.endRecording();
                renderNode.setRenderEffect(k);
                Canvas canvas = (Canvas) gwaVar.d;
                canvas.save();
                path = yVar.f;
                path.rewind();
                if (fArr == null) {
                    path.addRect(rectF, Path.Direction.CW);
                } else {
                    path.addRoundRect(rectF, fArr, Path.Direction.CW);
                }
                canvas.clipPath(path);
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                float f2 = 1.0f / f;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(renderNode);
                canvas.restore();
            }
        }
    }

    public static Canvas b(y yVar, myf myfVar, RectF rectF, un2 un2Var, float f) {
        Shader.TileMode tileMode;
        tileMode = Shader.TileMode.DECAL;
        RenderEffect k = k(un2Var, f, tileMode);
        if (k == null) {
            return null;
        }
        int floor = ((int) Math.floor(rectF.left * f)) - 1;
        int floor2 = ((int) Math.floor(rectF.top * f)) - 1;
        int ceil = ((int) Math.ceil(rectF.right * f)) + 1;
        int ceil2 = ((int) Math.ceil(rectF.bottom * f)) + 1;
        if (!yVar.p((ceil2 - floor2) * (ceil - floor))) {
            return null;
        }
        RenderNode renderNode = new RenderNode("widget-filter");
        myfVar.d = floor;
        myfVar.e = floor2;
        renderNode.setPosition(floor, floor2, ceil, ceil2);
        renderNode.setRenderEffect(k);
        myfVar.c = renderNode;
        RecordingCanvas beginRecording = renderNode.beginRecording();
        beginRecording.translate(-myfVar.d, -myfVar.e);
        beginRecording.scale(f, f);
        return beginRecording;
    }

    public static Canvas c(int i, int i2, Object obj) {
        RenderNode h = pn0.h(obj);
        h.setPosition(0, 0, i, i2);
        return h.beginRecording();
    }

    public static int d(WindowInsets windowInsets) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(3);
        if (roundedCorner == null) {
            return 0;
        }
        return roundedCorner.getRadius();
    }

    public static int e(WindowInsets windowInsets) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(2);
        if (roundedCorner == null) {
            return 0;
        }
        return roundedCorner.getRadius();
    }

    public static void f(Canvas canvas, Path path) {
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
    }

    public static RenderEffect g() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.125f);
        return RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
    }

    public static Bitmap h(byte[] bArr, int i, BitmapFactory.Options options, int i2) {
        int i3 = 0;
        if (i2 != -1) {
            if (options == null) {
                options = new BitmapFactory.Options();
            }
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int max = Math.max(options.outWidth, options.outHeight); max > i2; max /= 2) {
                options.inSampleSize <<= 1;
            }
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (decodeByteArray == null) {
            throw c78.a("Could not decode image data", new IllegalStateException());
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            e94 e94Var = new e94(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (e94Var.c()) {
                case 3:
                case 4:
                    i3 = yv7.J2;
                    break;
                case 5:
                case 8:
                    i3 = yv7.s4;
                    break;
                case 6:
                case 7:
                    i3 = 90;
                    break;
            }
            if (i3 == 0) {
                return decodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i3);
            return Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
        } finally {
        }
    }

    public static void i(Context context, ux2 ux2Var) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            telephonyManager.getClass();
            ds7 ds7Var = new ds7(ux2Var);
            telephonyManager.registerTelephonyCallback((Executor) ux2Var.b, ds7Var);
            telephonyManager.unregisterTelephonyCallback(ds7Var);
        } catch (RuntimeException unused) {
            ux2Var.i(5);
        }
    }

    public static void j(Canvas canvas, Object obj) {
        canvas.drawRenderNode(pn0.h(obj));
    }

    public static RenderEffect k(un2 un2Var, float f, Shader.TileMode tileMode) {
        BlendMode blendMode;
        Shader.TileMode tileMode2;
        RenderEffect renderEffect = null;
        int i = 0;
        while (true) {
            int[] iArr = (int[]) un2Var.b;
            if (i >= iArr.length) {
                return renderEffect;
            }
            float f2 = ((float[]) un2Var.f)[i];
            int i2 = iArr[i];
            if (i2 == 0) {
                float f3 = f2 * f;
                float f4 = f3 > 0.5f ? (f3 - 0.5f) / 0.57735f : 0.0f;
                if (f4 > 0.0f) {
                    renderEffect = renderEffect == null ? RenderEffect.createBlurEffect(f4, f4, tileMode) : RenderEffect.createBlurEffect(f4, f4, renderEffect, tileMode);
                }
            } else if (i2 != 1) {
                if (i2 == 9) {
                    if (renderEffect == null) {
                        renderEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
                    }
                    RenderEffect createOffsetEffect = RenderEffect.createOffsetEffect(((float[]) un2Var.d)[i] * f, ((float[]) un2Var.e)[i] * f, RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(((int[]) un2Var.c)[i], PorterDuff.Mode.SRC_IN), renderEffect));
                    float f5 = (f2 / 2.0f) * f;
                    float f6 = f5 > 0.5f ? (f5 - 0.5f) / 0.57735f : 0.0f;
                    if (f6 > 0.0f) {
                        tileMode2 = Shader.TileMode.DECAL;
                        createOffsetEffect = RenderEffect.createBlurEffect(f6, f6, createOffsetEffect, tileMode2);
                    }
                    blendMode = BlendMode.SRC_OVER;
                    renderEffect = RenderEffect.createBlendModeEffect(createOffsetEffect, renderEffect, blendMode);
                }
            } else if (renderEffect == null) {
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setScale(f2, f2, f2, 1.0f);
                renderEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            } else {
                ColorMatrix colorMatrix2 = new ColorMatrix();
                colorMatrix2.setScale(f2, f2, f2, 1.0f);
                renderEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix2), renderEffect);
            }
            i++;
        }
    }

    public static void l(myf myfVar, float f) {
        RenderNode h = pn0.h(myfVar.c);
        h.endRecording();
        myfVar.a.save();
        float f2 = 1.0f / f;
        myfVar.a.scale(f2, f2);
        myfVar.a.drawRenderNode(h);
        myfVar.a.restore();
    }

    public static void m(Object obj) {
        pn0.h(obj).endRecording();
    }

    public static dv5 n(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        TreeSet treeSet = new TreeSet(Comparator$-EL.reversed(Comparator$-CC.comparing(new v10((byte) 0))));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor a2 = jz.a(it.next());
            if (a2.getStandard() == 1) {
                byte[] descriptor = a2.getDescriptor();
                if (descriptor.length != 3) {
                    cdg.g("AudioDescriptorUtil", "Invalid SAD length: " + descriptor.length);
                } else {
                    byte b2 = descriptor[0];
                    int i = (b2 & 7) + 1;
                    if (((b2 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(t7f.v(i)));
                    }
                }
            }
        }
        return dv5.q(treeSet);
    }

    public static RenderEffect o() {
        RenderEffect renderEffect = b;
        if (renderEffect != null) {
            return renderEffect;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(3.0f);
        RenderEffect createColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
        b = createColorFilterEffect;
        return createColorFilterEffect;
    }

    public static boolean p(Object obj) {
        return obj != null && pn0.h(obj).hasDisplayList();
    }

    public static boolean q() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static Bitmap r(Bitmap bitmap) {
        return Build.VERSION.SDK_INT >= 31 ? bitmap.asShared() : bitmap;
    }

    public static boolean s(MediaDrm mediaDrm, String str, int i) {
        return mediaDrm.requiresSecureDecoder(str, i);
    }

    public static float t(View view) {
        float f;
        int identifier;
        float f2;
        if (Build.VERSION.SDK_INT >= 31) {
            WindowInsets rootWindowInsets = view != null ? view.getRootWindowInsets() : null;
            if (rootWindowInsets == null) {
                f2 = -1.0f;
            } else {
                f2 = rootWindowInsets.getRoundedCorner(0) != null ? r5.getRadius() : 0.0f;
            }
            if (f2 >= 0.0f) {
                return f2;
            }
        }
        float f3 = a;
        if (f3 >= 0.0f) {
            return f3;
        }
        try {
            Resources system = Resources.getSystem();
            f = system.getIdentifier("rounded_corner_radius_top", "dimen", "android") != 0 ? system.getDimensionPixelSize(r3) : 0.0f;
            if (f <= 0.0f && (identifier = system.getIdentifier("rounded_corner_radius", "dimen", "android")) != 0) {
                f = system.getDimensionPixelSize(identifier);
            }
        } catch (Exception unused) {
            f = 0.0f;
        }
        float max = Math.max(0.0f, f);
        a = max;
        return max;
    }

    public static void u(Object obj, float f) {
        pn0.h(obj).setAlpha(f);
    }

    public static void v(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void w(int i, Paint paint) {
        BlendMode blendMode;
        switch (i) {
            case 1:
                blendMode = BlendMode.PLUS;
                break;
            case 2:
                blendMode = BlendMode.SCREEN;
                break;
            case 3:
                blendMode = BlendMode.COLOR_DODGE;
                break;
            case 4:
                blendMode = BlendMode.OVERLAY;
                break;
            case 5:
                blendMode = BlendMode.SOFT_LIGHT;
                break;
            case 6:
                blendMode = BlendMode.COLOR_BURN;
                break;
            default:
                blendMode = null;
                break;
        }
        paint.setBlendMode(blendMode);
    }

    public static void x(Object obj, float f) {
        ((RenderNode) obj).setRenderEffect(f > 0.0f ? RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP) : null);
    }

    public static void y(Object obj, float f, float[] fArr) {
        pn0.h(obj).setRenderEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(fArr), RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP)));
    }

    public static void z(MediaDrm mediaDrm, byte[] bArr, uo8 uo8Var) {
        LogSessionId logSessionId;
        LogSessionId a2 = uo8Var.a();
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (a2.equals(logSessionId)) {
            return;
        }
        MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
        playbackComponent.getClass();
        playbackComponent.setLogSessionId(a2);
    }
}
