// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class vdb extends FrameLayout implements View.OnClickListener {
    public final lm E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public tdb a;
    public tdb b;
    public lj5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ca8 h;
    public final d73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final lm y;

    public vdb(Context context, ca8 ca8Var, d73 d73Var) {
        super(context);
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = new Matrix();
        this.f = new float[2];
        this.s = new Rect();
        this.w = new RectF();
        Paint paint = new Paint(1);
        this.x = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        this.F = new Path();
        this.H = false;
        this.h = ca8Var;
        this.n = d73Var;
        this.y = new lm(ca8Var, 0L, 120L, new LinearInterpolator());
        this.E = new lm(ca8Var, 0L, 360L, q53.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(cdb cdbVar) {
        if (cdbVar == null || cdbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cdbVar.T0.size(); i++) {
            if (((qjc) cdbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((qjc) cdbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, dx3 dx3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, dx3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, dx3 dx3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        lj5 lj5Var = this.c;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.c = null;
        }
        int i = 0;
        while (true) {
            int childCount = getChildCount();
            frameLayout = this.d;
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (childAt != frameLayout) {
                removeView(childAt);
                i--;
            }
            i++;
        }
        this.b = null;
        this.E.e(true, 0.0f);
        invalidate();
        b(false);
        this.r = arrayList;
        if (arrayList == null) {
            return;
        }
        this.H = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
            if (mediaArea != null && mediaArea.coordinates != null) {
                if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    cfb cfbVar = new cfb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, dx3Var);
                    if (storyItem != null) {
                        cfbVar.c(storyItem.views, false);
                    }
                    f4f.a(cfbVar);
                    view = cfbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    j2d j2dVar = new j2d();
                    j2dVar.c = tL_mediaAreaWeather.emoji;
                    j2dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    sg6 sg6Var = new sg6(getContext(), gl.p);
                    sg6Var.setMaxWidth(gl.q.x);
                    sg6Var.setIsVideo(true);
                    sg6Var.d(bgc.t0, j2dVar.c);
                    sg6Var.setText(j2dVar.a());
                    sg6Var.e(3, tL_mediaAreaWeather.color);
                    view = new udb(getContext(), sg6Var, mediaArea);
                } else {
                    view = new tdb(getContext(), this.h, mediaArea);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = mediaArea.coordinates.w;
            }
        }
        frameLayout.bringToFront();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        RectF rectF;
        float f;
        if (view == this.d) {
            tdb tdbVar = this.b;
            float d = this.y.d((tdbVar == null || !tdbVar.s || tdbVar.x) ? false : true);
            tdb tdbVar2 = this.b;
            boolean z = tdbVar2 != null && tdbVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), nr7.d4, 31);
                canvas2.drawColor(ctb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof tdb) {
                        lm lmVar = ((tdb) childAt).a;
                        tdb tdbVar3 = this.b;
                        float d3 = lmVar.d(childAt == tdbVar3 && tdbVar3.s);
                        if (d3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i2 = (int) (d3 * 255.0f);
                            Paint paint = this.x;
                            paint.setAlpha(i2);
                            canvas2.drawRoundRect(rectF, rectF.height() * 0.2f, rectF.height() * 0.2f, paint);
                            canvas2.restore();
                        }
                    }
                }
                f = 0.2f;
                canvas2.restore();
            } else {
                canvas2 = canvas;
                rectF = rectF2;
                f = 0.2f;
            }
            if ((z || d2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.G;
                if (bitmap == null) {
                    bitmap = ((aa8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(ctb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    tdb tdbVar4 = this.a;
                    float S1 = gl.S1(1.0f, (tdbVar4.y ? tdbVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = gl.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.G.getWidth();
                    int height = this.G.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.G, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * S1, this.a.getScaleY() * S1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.G;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.G = null;
                }
            }
            invalidate();
        } else if (view instanceof tdb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((tdb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (this.H) {
            return;
        }
        this.H = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof tdb) {
                tdb tdbVar = (tdb) childAt;
                ubb ubbVar = tdbVar.I;
                if (tdbVar.w) {
                    gl.r(ubbVar);
                    gl.e3(ubbVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0405  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        float f;
        Object[] objArr;
        tdb tdbVar;
        float f2;
        float f3;
        ArrayList arrayList;
        int i;
        float f4;
        float f5;
        boolean z;
        if (view instanceof tdb) {
            byte b = 12;
            byte b2 = 3;
            byte b3 = 1;
            int i2 = 0;
            if (view instanceof cfb) {
                cfb cfbVar = (cfb) view;
                TL_stories.MediaArea mediaArea = cfbVar.b;
                xa8 xa8Var = ((aa8) this).J;
                boolean z2 = xa8Var.s1;
                wa8 wa8Var = xa8Var.E1;
                if (!z2 && wa8Var.a != null) {
                    m99 d = m99.d(mediaArea.reaction);
                    if (!d.equals(m99.d(wa8Var.a.sent_reaction))) {
                        xa8Var.E0(d);
                    }
                }
                cfbVar.performHapticFeedback(3);
                cfbVar.L.a.w0(false);
                dx3 dx3Var = xa8Var.a1;
                Random random = dx3Var.h;
                FrameLayout frameLayout = dx3Var.H;
                ArrayList arrayList2 = dx3Var.G;
                if (arrayList2.size() <= 12) {
                    m99 d2 = m99.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = a87.U(vl.e(dx3Var.b, d2.g));
                    }
                    float measuredHeight = cfbVar.getMeasuredHeight();
                    float measuredWidth = cfbVar.getMeasuredWidth();
                    View view2 = (View) cfbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f3 = view2.getWidth() * 0.4f;
                        f2 = f3;
                    } else {
                        f2 = measuredHeight;
                        f3 = measuredWidth;
                    }
                    String p = dx3.p(str);
                    int hashCode = cfbVar.hashCode();
                    boolean z3 = cfbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        arrayList = arrayList2;
                        boolean d3 = dx3Var.d(p, hashCode, null, null, -1, false, false, f3, f2, z3);
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                        if (d3) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            cx3 cx3Var = (cx3) m00.g(1, arrayList);
                            cx3Var.getClass();
                            cx3Var.e = f5;
                            cx3Var.d = f4;
                            cx3Var.a = cfbVar.getTranslationX() - (cx3Var.d / 2.0f);
                            float translationY = cfbVar.getTranslationY();
                            float f6 = cx3Var.d;
                            cx3Var.b = translationY - (1.5f * f6);
                            boolean z4 = cx3Var.m;
                            float f7 = cx3Var.a;
                            if (z4) {
                                cx3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                cx3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                    } else {
                        arrayList = arrayList2;
                        i = hashCode;
                        f4 = f3;
                        f5 = f2;
                        z = z3;
                    }
                    float f8 = 100.0f;
                    if (d2.g == 0 || cfbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i3 = 0;
                    while (i2 < arrayList.size()) {
                        float f9 = f8;
                        float f10 = f4;
                        dx3 dx3Var2 = dx3Var;
                        if (((cx3) arrayList.get(i2)).k == d2.g) {
                            i3++;
                        }
                        i2++;
                        dx3Var = dx3Var2;
                        f8 = f9;
                        f4 = f10;
                    }
                    dx3 dx3Var3 = dx3Var;
                    float f11 = f8;
                    float f12 = f4;
                    if (i3 < 4) {
                        cx3 cx3Var2 = new cx3();
                        cx3Var2.j = xl.a(cfbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!cx3Var2.i) {
                            cx3Var2.f = ((random.nextInt() % 101) / f11) * (f12 / 4.0f);
                            cx3Var2.g = ((random.nextInt() % 101) / f11) * (f5 / 4.0f);
                        }
                        cx3Var2.p = i;
                        cx3Var2.q = null;
                        cx3Var2.k = d2.g;
                        cx3Var2.m = z;
                        cx3Var2.e = f5;
                        cx3Var2.d = f12;
                        cx3Var2.a = cfbVar.getTranslationX() - (cx3Var2.d / 2.0f);
                        float translationY2 = cfbVar.getTranslationY();
                        float f13 = cx3Var2.d;
                        cx3Var2.b = translationY2 - (1.5f * f13);
                        cx3Var2.a = ((-f13) * 1.8f) + cx3Var2.a;
                        if (dx3Var3.n) {
                            cx3Var2.j.f(frameLayout);
                        }
                        arrayList.add(cx3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                gl.e3(new ubb(this, b2), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((aa8) this).I.L(new ov1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    y01.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    y01.u(getContext(), "https://" + fg7.s1(bgc.t0).N2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                qv8 qv8Var = new qv8(b2, b3);
                qv8Var.w = true;
                qv8Var.T0 = this.b.b;
                qv8Var.setResourceProvider(this.n);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                TL_stories.MediaArea mediaArea3 = this.b.b;
                if (mediaArea3 instanceof TL_stories.TL_mediaAreaVenue) {
                    TL_stories.TL_mediaAreaVenue tL_mediaAreaVenue = (TL_stories.TL_mediaAreaVenue) mediaArea3;
                    TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                    tL_messageMediaVenue.venue_id = tL_mediaAreaVenue.venue_id;
                    tL_messageMediaVenue.venue_type = tL_mediaAreaVenue.venue_type;
                    tL_messageMediaVenue.title = tL_mediaAreaVenue.title;
                    tL_messageMediaVenue.address = tL_mediaAreaVenue.address;
                    tL_messageMediaVenue.provider = tL_mediaAreaVenue.provider;
                    tL_messageMediaVenue.geo = tL_mediaAreaVenue.geo;
                    tL_message.media = tL_messageMediaVenue;
                } else if (!(mediaArea3 instanceof TL_stories.TL_mediaAreaGeoPoint)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    qv8Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                qv8Var.V0 = false;
                qv8Var.F0(new a87(bgc.t0, tL_message, false, false));
                ((aa8) this).I.L(qv8Var);
                this.b = null;
                invalidate();
                return;
            }
            tdb tdbVar2 = (tdb) view;
            this.a = tdbVar2;
            this.b = tdbVar2;
            invalidate();
            lj5 lj5Var = this.c;
            if (lj5Var != null) {
                lj5Var.f(true);
                this.c = null;
            }
            lj5 lj5Var2 = new lj5(getContext(), 0);
            Paint paint = new Paint(1);
            lj5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(lj5Var2.w));
            rf0 rf0Var = new rf0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new kj5(lj5Var2, r8));
            lj5Var2.b0 = rf0Var;
            rf0Var.setCallback(lj5Var2);
            lj5Var2.p(0.0f, this.b.getTranslationX() - gl.M(8.0f));
            lj5Var2.d = 5000L;
            this.c = lj5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) ve6.M0(2131744093, null));
            } else {
                if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift)) {
                    if (!(mediaArea4 instanceof TL_stories.TL_mediaAreaUrl)) {
                        f = 8.0f;
                        spannableStringBuilder.append((CharSequence) ve6.M0(2131744094, null));
                        objArr = false;
                        SpannableString spannableString = new SpannableString(">");
                        zn2 zn2Var = new zn2(R.drawable.photos_arrow, 0);
                        float M = gl.M(objArr != false ? 1.0f : 2.0f);
                        float M2 = gl.M(objArr != false ? 0.0f : 1.0f);
                        zn2Var.r = M;
                        zn2Var.s = M2;
                        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
                        SpannableString spannableString2 = new SpannableString("<");
                        zn2 zn2Var2 = new zn2(R.drawable.attach_arrow_right, 0);
                        float M3 = gl.M(objArr != false ? -1.0f : -2.0f);
                        float M4 = gl.M(objArr != false ? 0.0f : 1.0f);
                        zn2Var2.r = M3;
                        zn2Var2.s = M4;
                        zn2Var2.I = -1.0f;
                        zn2Var2.J = 1.0f;
                        spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 33);
                        if (gl.K1(spannableStringBuilder)) {
                        }
                        gl.H2(spannableStringBuilder, spannableString, ">");
                        lj5Var2.u(spannableStringBuilder);
                        lj5Var2.r0 = new sdb(this, lj5Var2, r8);
                        float f14 = objArr != false ? 100 : 50;
                        if (this.b.getTranslationY() - ((float) gl.M(f14)) < ((float) gl.M(100.0f))) {
                        }
                        lj5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                        tdbVar = this.b;
                        if (tdbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
                        }
                        tdb tdbVar3 = this.b;
                        if (r8 != 0) {
                        }
                        lj5Var2.setOnClickListener(new mxa(this, b));
                        lj5Var2.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
                        this.d.addView(lj5Var2, uxe.c(f14, -1));
                        lj5Var2.w();
                        b(true);
                    }
                    lj5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) ve6.M0(2131744239, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    f = 8.0f;
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), gl.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ctb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ch8(b3), length, spannableStringBuilder.length(), 33);
                    lj5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    objArr = true;
                    SpannableString spannableString3 = new SpannableString(">");
                    zn2 zn2Var3 = new zn2(R.drawable.photos_arrow, 0);
                    float M5 = gl.M(objArr != false ? 1.0f : 2.0f);
                    float M22 = gl.M(objArr != false ? 0.0f : 1.0f);
                    zn2Var3.r = M5;
                    zn2Var3.s = M22;
                    spannableString3.setSpan(zn2Var3, 0, spannableString3.length(), 33);
                    SpannableString spannableString22 = new SpannableString("<");
                    zn2 zn2Var22 = new zn2(R.drawable.attach_arrow_right, 0);
                    float M32 = gl.M(objArr != false ? -1.0f : -2.0f);
                    float M42 = gl.M(objArr != false ? 0.0f : 1.0f);
                    zn2Var22.r = M32;
                    zn2Var22.s = M42;
                    zn2Var22.I = -1.0f;
                    zn2Var22.J = 1.0f;
                    spannableString22.setSpan(zn2Var22, 0, spannableString22.length(), 33);
                    if (gl.K1(spannableStringBuilder)) {
                        spannableString3 = spannableString22;
                    }
                    gl.H2(spannableStringBuilder, spannableString3, ">");
                    lj5Var2.u(spannableStringBuilder);
                    lj5Var2.r0 = new sdb(this, lj5Var2, r8);
                    float f142 = objArr != false ? 100 : 50;
                    r8 = this.b.getTranslationY() - ((float) gl.M(f142)) < ((float) gl.M(100.0f)) ? (byte) 1 : (byte) 0;
                    lj5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
                    tdbVar = this.b;
                    if ((tdbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r8 == 0 ? (tdbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - gl.M(f142) >= gl.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + tdbVar.getTranslationY() <= getMeasuredHeight() - gl.M(120.0f))) {
                        tdb tdbVar32 = this.b;
                        if (r8 != 0) {
                            lj5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + tdbVar32.getTranslationY());
                        } else {
                            lj5Var2.setTranslationY((tdbVar32.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - gl.M(f142));
                        }
                    } else {
                        lj5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    lj5Var2.setOnClickListener(new mxa(this, b));
                    lj5Var2.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
                    this.d.addView(lj5Var2, uxe.c(f142, -1));
                    lj5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) ve6.M0(2131744095, null));
            }
            f = 8.0f;
            objArr = false;
            SpannableString spannableString32 = new SpannableString(">");
            zn2 zn2Var32 = new zn2(R.drawable.photos_arrow, 0);
            float M52 = gl.M(objArr != false ? 1.0f : 2.0f);
            float M222 = gl.M(objArr != false ? 0.0f : 1.0f);
            zn2Var32.r = M52;
            zn2Var32.s = M222;
            spannableString32.setSpan(zn2Var32, 0, spannableString32.length(), 33);
            SpannableString spannableString222 = new SpannableString("<");
            zn2 zn2Var222 = new zn2(R.drawable.attach_arrow_right, 0);
            float M322 = gl.M(objArr != false ? -1.0f : -2.0f);
            float M422 = gl.M(objArr != false ? 0.0f : 1.0f);
            zn2Var222.r = M322;
            zn2Var222.s = M422;
            zn2Var222.I = -1.0f;
            zn2Var222.J = 1.0f;
            spannableString222.setSpan(zn2Var222, 0, spannableString222.length(), 33);
            if (gl.K1(spannableStringBuilder)) {
            }
            gl.H2(spannableStringBuilder, spannableString32, ">");
            lj5Var2.u(spannableStringBuilder);
            lj5Var2.r0 = new sdb(this, lj5Var2, r8);
            float f1422 = objArr != false ? 100 : 50;
            if (this.b.getTranslationY() - ((float) gl.M(f1422)) < ((float) gl.M(100.0f))) {
            }
            lj5Var2.a = r8 != 0 ? (byte) 1 : (byte) 3;
            tdbVar = this.b;
            if (tdbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            tdb tdbVar322 = this.b;
            if (r8 != 0) {
            }
            lj5Var2.setOnClickListener(new mxa(this, b));
            lj5Var2.setPadding(gl.M(f), gl.M(f), gl.M(f), gl.M(f));
            this.d.addView(lj5Var2, uxe.c(f1422, -1));
            lj5Var2.w();
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof tdb) {
                tdb tdbVar = (tdb) childAt;
                TL_stories.MediaArea mediaArea = tdbVar.b;
                int measuredWidth = tdbVar.getMeasuredWidth();
                int measuredHeight = tdbVar.getMeasuredHeight();
                tdbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                tdbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                tdbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                tdbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof udb) {
                udb udbVar = (udb) childAt;
                TL_stories.MediaArea mediaArea2 = udbVar.a;
                int measuredWidth2 = udbVar.getMeasuredWidth();
                int measuredHeight2 = udbVar.getMeasuredHeight();
                udbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                udbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                udbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                udbVar.setRotation((float) mediaArea2.coordinates.rotation);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            FrameLayout frameLayout = this.d;
            if (childAt == frameLayout) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof tdb) {
                tdb tdbVar = (tdb) getChildAt(i3);
                tdbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((tdbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((tdbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof udb) {
                udb udbVar = (udb) getChildAt(i3);
                udbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((udbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((udbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lj5 lj5Var;
        if (getChildCount() == 0 || (lj5Var = this.c) == null || !lj5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            lj5 lj5Var2 = this.c;
            if (lj5Var2 != null) {
                lj5Var2.f(true);
                this.c = null;
            }
            this.b = null;
            invalidate();
            b(false);
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
