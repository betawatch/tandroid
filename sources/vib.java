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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class vib extends FrameLayout implements View.OnClickListener {
    public final gn E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public tib a;
    public tib b;
    public um5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ke8 h;
    public final s83 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final gn y;

    public vib(Context context, ke8 ke8Var, s83 s83Var) {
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
        this.h = ke8Var;
        this.n = s83Var;
        this.y = new gn(ke8Var, 0L, 120L, new LinearInterpolator());
        this.E = new gn(ke8Var, 0L, 360L, f73.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(dib dibVar) {
        if (dibVar == null || dibVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < dibVar.T0.size(); i++) {
            if (((voc) dibVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((voc) dibVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, uy3 uy3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, uy3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, uy3 uy3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        um5 um5Var = this.c;
        if (um5Var != null) {
            um5Var.f(true);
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
                    ckb ckbVar = new ckb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, uy3Var);
                    if (storyItem != null) {
                        ckbVar.c(storyItem.views, false);
                    }
                    r9f.a(ckbVar);
                    view = ckbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    u7d u7dVar = new u7d();
                    u7dVar.c = tL_mediaAreaWeather.emoji;
                    u7dVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    ek6 ek6Var = new ek6(getContext(), bm.p);
                    ek6Var.setMaxWidth(bm.q.x);
                    ek6Var.setIsVideo(true);
                    ek6Var.d(dlc.t0, u7dVar.c);
                    ek6Var.setText(u7dVar.a());
                    ek6Var.e(3, tL_mediaAreaWeather.color);
                    view = new uib(getContext(), ek6Var, mediaArea);
                } else {
                    view = new tib(getContext(), this.h, mediaArea);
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
            tib tibVar = this.b;
            float d = this.y.d((tibVar == null || !tibVar.s || tibVar.x) ? false : true);
            tib tibVar2 = this.b;
            boolean z = tibVar2 != null && tibVar2.x;
            float d2 = this.E.d(z);
            RectF rectF2 = this.w;
            if (d > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rv7.d4, 31);
                canvas2.drawColor(cyb.p1(d, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof tib) {
                        gn gnVar = ((tib) childAt).a;
                        tib tibVar3 = this.b;
                        float d3 = gnVar.d(childAt == tibVar3 && tibVar3.s);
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
                    bitmap = ((ie8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(cyb.p1(d2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    tib tibVar4 = this.a;
                    float U1 = bm.U1(1.0f, (tibVar4.y ? tibVar4.r.a(0.05f) : 1.0f) * 1.05f, d2);
                    canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = bm.P;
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
                    canvas2.scale(this.a.getScaleX() * U1, this.a.getScaleY() * U1, this.a.getPivotX(), this.a.getPivotY());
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
        } else if (view instanceof tib) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((tib) view).a(canvas);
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
            if (childAt instanceof tib) {
                tib tibVar = (tib) childAt;
                x8b x8bVar = tibVar.I;
                if (tibVar.w) {
                    bm.r(x8bVar);
                    bm.g3(x8bVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        tib tibVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof tib) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof ckb) {
                ckb ckbVar = (ckb) view;
                TL_stories.MediaArea mediaArea = ckbVar.b;
                ef8 ef8Var = ((ie8) this).J;
                boolean z3 = ef8Var.d1;
                df8 df8Var = ef8Var.p1;
                if (!z3 && df8Var.a != null) {
                    xd9 d = xd9.d(mediaArea.reaction);
                    if (!d.equals(xd9.d(df8Var.a.sent_reaction))) {
                        ef8Var.y0(d);
                    }
                }
                ckbVar.performHapticFeedback(3);
                ckbVar.L.a.w0(false);
                uy3 uy3Var = ef8Var.L0;
                Random random = uy3Var.h;
                FrameLayout frameLayout = uy3Var.H;
                ArrayList arrayList2 = uy3Var.G;
                if (arrayList2.size() <= 12) {
                    xd9 d2 = xd9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = ab7.U(qm.e(uy3Var.b, d2.g));
                    }
                    float measuredHeight = ckbVar.getMeasuredHeight();
                    float measuredWidth = ckbVar.getMeasuredWidth();
                    View view2 = (View) ckbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = uy3.p(str);
                    int hashCode = ckbVar.hashCode();
                    boolean z4 = ckbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = uy3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            ty3 ty3Var = (ty3) o40.h(1, arrayList2);
                            ty3Var.getClass();
                            ty3Var.e = f4;
                            ty3Var.d = f3;
                            ty3Var.a = ckbVar.getTranslationX() - (ty3Var.d / 2.0f);
                            float translationY = ckbVar.getTranslationY();
                            float f6 = ty3Var.d;
                            ty3Var.b = translationY - (1.5f * f6);
                            boolean z5 = ty3Var.m;
                            float f7 = ty3Var.a;
                            if (z5) {
                                ty3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                ty3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                        arrayList = arrayList2;
                    } else {
                        i = hashCode;
                        arrayList = arrayList2;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                    }
                    if (d2.g == 0 || ckbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        uy3 uy3Var2 = uy3Var;
                        float f8 = f5;
                        if (((ty3) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        uy3Var = uy3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    uy3 uy3Var3 = uy3Var;
                    if (i4 < 4) {
                        ty3 ty3Var2 = new ty3();
                        ty3Var2.j = sm.a(ckbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!ty3Var2.i) {
                            ty3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            ty3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        ty3Var2.p = i;
                        ty3Var2.q = null;
                        ty3Var2.k = d2.g;
                        ty3Var2.m = z2;
                        ty3Var2.e = f4;
                        ty3Var2.d = f3;
                        ty3Var2.a = ckbVar.getTranslationX() - (ty3Var2.d / f9);
                        float translationY2 = ckbVar.getTranslationY();
                        float f10 = ty3Var2.d;
                        ty3Var2.b = translationY2 - (1.5f * f10);
                        ty3Var2.a = ((-f10) * 1.8f) + ty3Var2.a;
                        if (uy3Var3.n) {
                            ty3Var2.j.f(frameLayout);
                        }
                        arrayList.add(ty3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                bm.g3(new x8b((Object) this, (byte) 16), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((ie8) this).I.L(new gw1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    v11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    v11.u(getContext(), "https://" + lj7.s1(dlc.t0).P2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                b09 b09Var = new b09(i2, (byte) 1);
                b09Var.w = true;
                b09Var.T0 = this.b.b;
                b09Var.setResourceProvider(this.n);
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
                    b09Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                b09Var.V0 = false;
                b09Var.H0(new ab7(dlc.t0, tL_message, false, false));
                ((ie8) this).I.L(b09Var);
                this.b = null;
                invalidate();
                return;
            }
            tib tibVar2 = (tib) view;
            this.a = tibVar2;
            this.b = tibVar2;
            invalidate();
            um5 um5Var = this.c;
            if (um5Var != null) {
                um5Var.f(true);
                this.c = null;
            }
            um5 um5Var2 = new um5(getContext(), 0);
            Paint paint = new Paint(1);
            um5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(um5Var2.w));
            wv9 wv9Var = new wv9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new tm5(um5Var2, r7));
            um5Var2.b0 = wv9Var;
            wv9Var.setCallback(um5Var2);
            um5Var2.p(0.0f, this.b.getTranslationX() - bm.M(8.0f));
            um5Var2.d = 5000L;
            this.c = um5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) hi6.M0(2131744004, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) hi6.M0(2131744006, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    um5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) hi6.M0(2131744150, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), bm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(cyb.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new jl8((byte) 1), length, spannableStringBuilder.length(), 33);
                    um5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    ip2 ip2Var = new ip2(R.drawable.photos_arrow, 0);
                    float M = bm.M(!z ? 1.0f : 2.0f);
                    float M2 = bm.M(!z ? 0.0f : 1.0f);
                    ip2Var.r = M;
                    ip2Var.s = M2;
                    spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    ip2 ip2Var2 = new ip2(R.drawable.attach_arrow_right, 0);
                    float M3 = bm.M(!z ? -1.0f : -2.0f);
                    float M4 = bm.M(z ? 0.0f : 1.0f);
                    ip2Var2.r = M3;
                    ip2Var2.s = M4;
                    ip2Var2.I = -1.0f;
                    ip2Var2.J = 1.0f;
                    spannableString2.setSpan(ip2Var2, 0, spannableString2.length(), 33);
                    if (bm.M1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    bm.J2(spannableStringBuilder, spannableString, ">");
                    um5Var2.u(spannableStringBuilder);
                    um5Var2.r0 = new seb((Object) this, (Object) um5Var2, (byte) 22);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) bm.M(f11)) < ((float) bm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    um5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    tibVar = this.b;
                    if ((tibVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (tibVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11) >= bm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + tibVar.getTranslationY() <= getMeasuredHeight() - bm.M(120.0f))) {
                        tib tibVar3 = this.b;
                        if (r7 == 0) {
                            um5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + tibVar3.getTranslationY());
                        } else {
                            um5Var2.setTranslationY((tibVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11));
                        }
                    } else {
                        um5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    um5Var2.setOnClickListener(new mra(this, (byte) 17));
                    um5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    this.d.addView(um5Var2, h3f.c(f11, -1));
                    um5Var2.w();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) hi6.M0(2131744005, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            ip2 ip2Var3 = new ip2(R.drawable.photos_arrow, 0);
            float M5 = bm.M(!z ? 1.0f : 2.0f);
            float M22 = bm.M(!z ? 0.0f : 1.0f);
            ip2Var3.r = M5;
            ip2Var3.s = M22;
            spannableString3.setSpan(ip2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            ip2 ip2Var22 = new ip2(R.drawable.attach_arrow_right, 0);
            float M32 = bm.M(!z ? -1.0f : -2.0f);
            float M42 = bm.M(z ? 0.0f : 1.0f);
            ip2Var22.r = M32;
            ip2Var22.s = M42;
            ip2Var22.I = -1.0f;
            ip2Var22.J = 1.0f;
            spannableString22.setSpan(ip2Var22, 0, spannableString22.length(), 33);
            if (bm.M1(spannableStringBuilder)) {
            }
            bm.J2(spannableStringBuilder, spannableString3, ">");
            um5Var2.u(spannableStringBuilder);
            um5Var2.r0 = new seb((Object) this, (Object) um5Var2, (byte) 22);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) bm.M(f112)) < ((float) bm.M(100.0f))) {
            }
            um5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            tibVar = this.b;
            if (tibVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            tib tibVar32 = this.b;
            if (r7 == 0) {
            }
            um5Var2.setOnClickListener(new mra(this, (byte) 17));
            um5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            this.d.addView(um5Var2, h3f.c(f112, -1));
            um5Var2.w();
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
            } else if (childAt instanceof tib) {
                tib tibVar = (tib) childAt;
                TL_stories.MediaArea mediaArea = tibVar.b;
                int measuredWidth = tibVar.getMeasuredWidth();
                int measuredHeight = tibVar.getMeasuredHeight();
                tibVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                tibVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                tibVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                tibVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof uib) {
                uib uibVar = (uib) childAt;
                TL_stories.MediaArea mediaArea2 = uibVar.a;
                int measuredWidth2 = uibVar.getMeasuredWidth();
                int measuredHeight2 = uibVar.getMeasuredHeight();
                uibVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                uibVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                uibVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                uibVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof tib) {
                tib tibVar = (tib) getChildAt(i3);
                tibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((tibVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((tibVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof uib) {
                uib uibVar = (uib) getChildAt(i3);
                uibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((uibVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((uibVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        um5 um5Var;
        if (getChildCount() == 0 || (um5Var = this.c) == null || !um5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            um5 um5Var2 = this.c;
            if (um5Var2 != null) {
                um5Var2.f(true);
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
