// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.widget.ImageView;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vjd extends ViewGroup implements zzc, AudioManager.OnAudioFocusChangeListener {
    public String H;
    public String I;
    public String J;
    public String K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public boolean O;
    public long P;
    public boolean Q;
    public float R;
    public int S;
    public boolean T;
    public final Paint U;
    public AsyncTask V;
    public boolean W;
    public final b0d a;
    public boolean a0;
    public final ei8 b;
    public boolean b0;
    public final nr8 c;
    public boolean c0;
    public final TextureView d;
    public boolean d0;
    public final ImageView e;
    public final RadialProgressView e0;
    public final ViewGroup f;
    public final ImageView f0;
    public final ImageView g0;
    public Bitmap h;
    public final ImageView h0;
    public AnimatorSet i0;
    public final rjd j0;
    public int k0;
    public int l0;
    public final ojd m0;
    public TextureView n;
    public final m36 n0;
    public final ojd o0;
    public byte r;
    public boolean s;
    public final sjd w;
    public boolean x;
    public String y;
    public static final Pattern p0 = Pattern.compile("(?:youtube(?:-nocookie)?\\.com/(?:[^/\\n\\s]+/\\S+/|(?:v|e(?:mbed)?)/|\\S*?[?&]v=)|youtu\\.be/)([a-zA-Z0-9_-]{11})");
    public static final Pattern q0 = Pattern.compile("https?://(?:(?:www|(player))\\.)?vimeo(pro)?\\.com/(?!(?:channels|album)/[^/?#]+/?(?:$|[?#])|[^/]+/review/|ondemand/)(?:.*?/)?(?:(?:play_redirect_hls|moogaloop\\.swf)\\?clip_id=)?(?:videos?/)?([0-9]+)(?:/[\\da-f]+)?/?(?:[?&].*)?(?:[#].*)?$");
    public static final Pattern r0 = Pattern.compile("(?:coub:|https?://(?:coub\\.com/(?:view|embed|coubs)/|c-cdn\\.coub\\.com/fb-player\\.swf\\?.*\\bcoub(?:ID|id)=))([\\da-z]+)");
    public static final Pattern s0 = Pattern.compile("^https?://(?:www\\.)?aparat\\.com/(?:v/|video/video/embed/videohash/)([a-zA-Z0-9]+)");
    public static final Pattern t0 = Pattern.compile("https?://clips\\.twitch\\.tv/(?:[^/]+/)*([^/?#&]+)");
    public static final Pattern u0 = Pattern.compile("https?://(?:(?:www\\.)?twitch\\.tv/|player\\.twitch\\.tv/\\?.*?\\bchannel=)([^/#?]+)");
    public static final Pattern v0 = Pattern.compile("fileList\\s*=\\s*JSON\\.parse\\('([^']+)'\\)");
    public static final Pattern w0 = Pattern.compile("clipInfo\\s*=\\s*(\\{[^']+\\});");
    public static final Pattern x0 = Pattern.compile("\"sts\"\\s*:\\s*(\\d+)");
    public static final Pattern y0 = Pattern.compile("\"assets\":.+?\"js\":\\s*(\"[^\"]+\")");
    public static final Pattern z0 = Pattern.compile("\\.sig\\|\\|([a-zA-Z0-9$]+)\\(");
    public static final Pattern A0 = Pattern.compile("[\"']signature[\"']\\s*,\\s*([a-zA-Z0-9$]+)\\(");
    public static final Pattern B0 = Pattern.compile("var\\s");
    public static final Pattern C0 = Pattern.compile("return(?:\\s+|$)");
    public static final Pattern D0 = Pattern.compile("[()]");
    public static final Pattern E0 = Pattern.compile(".*?-([a-zA-Z0-9_-]+)(?:/watch_as3|/html5player(?:-new)?|(?:/[a-z]{2}_[A-Z]{2})?/base)?\\.([a-z]+)$");

    public vjd(Activity activity, boolean z, sjd sjdVar) {
        super(activity);
        final byte b = 1;
        this.M = true;
        Paint paint = new Paint();
        this.U = paint;
        final byte b2 = 0;
        this.m0 = new ojd(this, b2);
        this.n0 = new m36(this, (byte) 6);
        this.o0 = new ojd(this, b);
        setWillNotDraw(false);
        this.w = sjdVar;
        paint.setColor(-16777216);
        nr8 nr8Var = new nr8((byte) 1, activity, this);
        this.c = nr8Var;
        addView(nr8Var, zdf.e(-1, -1, 17));
        ei8 ei8Var = new ei8(activity, activity);
        this.b = ei8Var;
        final t6c t6cVar = new t6c((Object) this, (byte) 26);
        ei8Var.addJavascriptInterface(new Object(t6cVar) { // from class: org.telegram.ui.Components.WebPlayerView$JavaScriptInterface
            public final t6c a;

            {
                this.a = t6cVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                vjd vjdVar = (vjd) this.a.b;
                AsyncTask asyncTask = vjdVar.V;
                if (asyncTask == null || asyncTask.isCancelled()) {
                    return;
                }
                AsyncTask asyncTask2 = vjdVar.V;
                if (asyncTask2 instanceof ujd) {
                    ujd ujdVar = (ujd) asyncTask2;
                    int i = ujd.f;
                    String[] strArr = ujdVar.c;
                    strArr[0] = strArr[0].replace(ujdVar.d, "/signature/" + str);
                    ujdVar.b.countDown();
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = ei8Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = sjdVar.h();
        this.f = h;
        TextureView textureView = new TextureView(activity);
        this.d = textureView;
        textureView.setPivotX(0.0f);
        textureView.setPivotY(0.0f);
        if (h != null) {
            h.addView(textureView);
            ImageView imageView = new ImageView(activity);
            this.e = imageView;
            imageView.setBackgroundColor(-65536);
            imageView.setPivotX(0.0f);
            imageView.setPivotY(0.0f);
            imageView.setVisibility(4);
            h.addView(imageView);
        } else {
            nr8Var.addView(textureView, zdf.e(-1, -1, 17));
        }
        b0d b0dVar = new b0d();
        this.a = b0dVar;
        b0dVar.N = this;
        b0dVar.z0(textureView);
        rjd rjdVar = new rjd(this, activity);
        this.j0 = rjdVar;
        if (h != null) {
            h.addView(rjdVar);
        } else {
            addView(rjdVar, zdf.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.e0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, zdf.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.f0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        rjdVar.addView(imageView2, zdf.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: njd
            public final /* synthetic */ vjd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vjd vjdVar = this.b;
                switch (b3) {
                    case 0:
                        if (vjdVar.x && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.a0 = !vjdVar.a0;
                            vjdVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        b0d b0dVar2 = vjdVar.a;
                        if (vjdVar.x && vjdVar.y != null) {
                            if (b0dVar2.d == null) {
                                vjdVar.i();
                            }
                            if (b0dVar2.c0()) {
                                b0dVar2.f0();
                            } else {
                                vjdVar.c0 = false;
                                b0dVar2.g0();
                            }
                            vjdVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = vjdVar.f;
                        boolean z2 = vjdVar.M;
                        sjd sjdVar2 = vjdVar.w;
                        rjd rjdVar2 = vjdVar.j0;
                        nr8 nr8Var2 = vjdVar.c;
                        TextureView textureView2 = vjdVar.d;
                        if (textureView2 != null && sjdVar2.i() && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.d0 = true;
                            if (!vjdVar.b0) {
                                vjdVar.a0 = false;
                                sjdVar2.a(true, vjdVar.o0, nr8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) nr8Var2.getParent();
                                if (viewGroup2 != vjdVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(nr8Var2);
                                    }
                                    vjdVar.addView(nr8Var2, 0, zdf.e(-1, -1, 17));
                                    nr8Var2.measure(View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredHeight() - cm.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = vjdVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    vjdVar.h = null;
                                }
                                vjdVar.W = true;
                                vjdVar.b0 = false;
                                vjdVar.n();
                                vjdVar.o();
                                vjdVar.k();
                                vjdVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    nr8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) rjdVar2.getParent();
                                if (viewGroup3 != vjdVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(rjdVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(rjdVar2);
                                    } else {
                                        vjdVar.addView(rjdVar2, 1);
                                    }
                                }
                                rjdVar2.d(false, false);
                                sjdVar2.a(false, null, nr8Var2.getAspectRatio(), z2);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ImageView imageView3 = new ImageView(activity);
        this.g0 = imageView3;
        imageView3.setScaleType(scaleType);
        rjdVar.addView(imageView3, zdf.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) { // from class: njd
            public final /* synthetic */ vjd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vjd vjdVar = this.b;
                switch (b3) {
                    case 0:
                        if (vjdVar.x && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.a0 = !vjdVar.a0;
                            vjdVar.l(true);
                            break;
                        }
                        break;
                    case 1:
                        b0d b0dVar2 = vjdVar.a;
                        if (vjdVar.x && vjdVar.y != null) {
                            if (b0dVar2.d == null) {
                                vjdVar.i();
                            }
                            if (b0dVar2.c0()) {
                                b0dVar2.f0();
                            } else {
                                vjdVar.c0 = false;
                                b0dVar2.g0();
                            }
                            vjdVar.n();
                            break;
                        }
                        break;
                    default:
                        ViewGroup viewGroup = vjdVar.f;
                        boolean z2 = vjdVar.M;
                        sjd sjdVar2 = vjdVar.w;
                        rjd rjdVar2 = vjdVar.j0;
                        nr8 nr8Var2 = vjdVar.c;
                        TextureView textureView2 = vjdVar.d;
                        if (textureView2 != null && sjdVar2.i() && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.d0 = true;
                            if (!vjdVar.b0) {
                                vjdVar.a0 = false;
                                sjdVar2.a(true, vjdVar.o0, nr8Var2.getAspectRatio(), z2);
                                break;
                            } else {
                                ViewGroup viewGroup2 = (ViewGroup) nr8Var2.getParent();
                                if (viewGroup2 != vjdVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(nr8Var2);
                                    }
                                    vjdVar.addView(nr8Var2, 0, zdf.e(-1, -1, 17));
                                    nr8Var2.measure(View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredHeight() - cm.M(10.0f), TLObject.FLAG_30));
                                }
                                Bitmap bitmap = vjdVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    vjdVar.h = null;
                                }
                                vjdVar.W = true;
                                vjdVar.b0 = false;
                                vjdVar.n();
                                vjdVar.o();
                                vjdVar.k();
                                vjdVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    nr8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) rjdVar2.getParent();
                                if (viewGroup3 != vjdVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(rjdVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(rjdVar2);
                                    } else {
                                        vjdVar.addView(rjdVar2, 1);
                                    }
                                }
                                rjdVar2.d(false, false);
                                sjdVar2.a(false, null, nr8Var2.getAspectRatio(), z2);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        if (z) {
            ImageView imageView4 = new ImageView(activity);
            this.h0 = imageView4;
            imageView4.setScaleType(scaleType);
            rjdVar.addView(imageView4, zdf.e(56, 48, 53));
            final byte b3 = 2;
            imageView4.setOnClickListener(new View.OnClickListener(this) { // from class: njd
                public final /* synthetic */ vjd b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    vjd vjdVar = this.b;
                    switch (b32) {
                        case 0:
                            if (vjdVar.x && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                                vjdVar.a0 = !vjdVar.a0;
                                vjdVar.l(true);
                                break;
                            }
                            break;
                        case 1:
                            b0d b0dVar2 = vjdVar.a;
                            if (vjdVar.x && vjdVar.y != null) {
                                if (b0dVar2.d == null) {
                                    vjdVar.i();
                                }
                                if (b0dVar2.c0()) {
                                    b0dVar2.f0();
                                } else {
                                    vjdVar.c0 = false;
                                    b0dVar2.g0();
                                }
                                vjdVar.n();
                                break;
                            }
                            break;
                        default:
                            ViewGroup viewGroup = vjdVar.f;
                            boolean z2 = vjdVar.M;
                            sjd sjdVar2 = vjdVar.w;
                            rjd rjdVar2 = vjdVar.j0;
                            nr8 nr8Var2 = vjdVar.c;
                            TextureView textureView2 = vjdVar.d;
                            if (textureView2 != null && sjdVar2.i() && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                                vjdVar.d0 = true;
                                if (!vjdVar.b0) {
                                    vjdVar.a0 = false;
                                    sjdVar2.a(true, vjdVar.o0, nr8Var2.getAspectRatio(), z2);
                                    break;
                                } else {
                                    ViewGroup viewGroup2 = (ViewGroup) nr8Var2.getParent();
                                    if (viewGroup2 != vjdVar) {
                                        if (viewGroup2 != null) {
                                            viewGroup2.removeView(nr8Var2);
                                        }
                                        vjdVar.addView(nr8Var2, 0, zdf.e(-1, -1, 17));
                                        nr8Var2.measure(View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredHeight() - cm.M(10.0f), TLObject.FLAG_30));
                                    }
                                    Bitmap bitmap = vjdVar.h;
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                        vjdVar.h = null;
                                    }
                                    vjdVar.W = true;
                                    vjdVar.b0 = false;
                                    vjdVar.n();
                                    vjdVar.o();
                                    vjdVar.k();
                                    vjdVar.m();
                                    textureView2.setVisibility(4);
                                    if (viewGroup != null) {
                                        viewGroup.addView(textureView2);
                                    } else {
                                        nr8Var2.addView(textureView2);
                                    }
                                    ViewGroup viewGroup3 = (ViewGroup) rjdVar2.getParent();
                                    if (viewGroup3 != vjdVar) {
                                        if (viewGroup3 != null) {
                                            viewGroup3.removeView(rjdVar2);
                                        }
                                        if (viewGroup != null) {
                                            viewGroup.addView(rjdVar2);
                                        } else {
                                            vjdVar.addView(rjdVar2, 1);
                                        }
                                    }
                                    rjdVar2.d(false, false);
                                    sjdVar2.a(false, null, nr8Var2.getAspectRatio(), z2);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        n();
        k();
        m();
        o();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if ((r2.find() ? r2.group(3) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if ((r2.find() ? r2.group(1) : null) != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        if (!str.endsWith(".mp4")) {
            try {
                Matcher matcher = p0.matcher(str);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        try {
            Matcher matcher2 = s0.matcher(str);
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        try {
            Matcher matcher3 = u0.matcher(str);
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
        try {
            Matcher matcher4 = q0.matcher(str);
        } catch (Exception e4) {
            pj4.g(e4, true);
        }
        try {
            Matcher matcher5 = t0.matcher(str);
        } catch (Exception e5) {
            pj4.g(e5, true);
        }
        try {
            Matcher matcher6 = r0.matcher(str);
            return (matcher6.find() ? matcher6.group(1) : null) != null;
        } catch (Exception e6) {
            pj4.g(e6, true);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00b6, code lost:
    
        r6 = r10;
        r10 = r10.getInputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00b9, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x00ba, code lost:
    
        r5 = r10;
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0131, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0090, code lost:
    
        if (r12 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bd, code lost:
    
        r10 = r6.getInputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c1, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0139, code lost:
    
        if (r6 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x013b, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013e, code lost:
    
        if (r11 != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0148, code lost:
    
        if (r10 != null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014d, code lost:
    
        r11 = new byte[32768];
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014f, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0154, code lost:
    
        if (r9.isCancelled() == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0156, code lost:
    
        r3 = r10.read(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015a, code lost:
    
        if (r3 > 0) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x015c, code lost:
    
        if (r12 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015e, code lost:
    
        r12 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0164, code lost:
    
        r12.append(new java.lang.String(r11, 0, r3, "UTF-8"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0170, code lost:
    
        if (r3 == (-1)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0172, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0182, code lost:
    
        if (r10 != null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0194, code lost:
    
        return r12.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0184, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0188, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0189, code lost:
    
        pj4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0174, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0175, code lost:
    
        pj4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0179, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x017d, code lost:
    
        pj4.g(r9, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x017b, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x017c, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0181, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0140, code lost:
    
        r6.getResponseCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0144, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0145, code lost:
    
        pj4.g(r11, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x013d, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x018d, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0092, code lost:
    
        r10 = new java.util.zip.GZIPInputStream(r6.getInputStream());
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x009c, code lost:
    
        r10 = r3.openConnection();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x00a2, code lost:
    
        if ((r10 instanceof java.net.HttpURLConnection) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00a4, code lost:
    
        r10 = (java.net.HttpURLConnection) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00a6, code lost:
    
        r10.setInstanceFollowRedirects(false);
        r10.setConnectTimeout(5000);
        r10.setReadTimeout(5000);
        r10.connect();
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(AsyncTask asyncTask, String str, HashMap hashMap, boolean z) {
        HttpURLConnection httpURLConnection;
        boolean z2 = false;
        try {
            URL url = new URL(str);
            String str2 = null;
            httpURLConnection = null;
            int i = 0;
            while (true) {
                try {
                    if (!py5.G(url)) {
                        break;
                    }
                    URLConnection openConnection = url.openConnection();
                    if (!(openConnection instanceof HttpURLConnection)) {
                        break;
                    }
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) openConnection;
                    try {
                        httpURLConnection2.setInstanceFollowRedirects(false);
                        httpURLConnection2.addRequestProperty("User-Agent", "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
                        if (z) {
                            httpURLConnection2.addRequestProperty("Accept-Encoding", "gzip, deflate");
                        }
                        httpURLConnection2.addRequestProperty("Accept-Language", "en-us,en;q=0.5");
                        httpURLConnection2.addRequestProperty("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                        httpURLConnection2.addRequestProperty("Accept-Charset", "ISO-8859-1,utf-8;q=0.7,*;q=0.7");
                        if (str2 != null) {
                            httpURLConnection2.setRequestProperty("Cookie", str2);
                        }
                        if (hashMap != null) {
                            for (Map.Entry entry : hashMap.entrySet()) {
                                httpURLConnection2.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        httpURLConnection2.setConnectTimeout(5000);
                        httpURLConnection2.setReadTimeout(5000);
                        int responseCode = httpURLConnection2.getResponseCode();
                        if (responseCode != 302 && responseCode != 301 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                            break;
                        }
                        i++;
                        if (i > 5) {
                            httpURLConnection2.disconnect();
                            return null;
                        }
                        String headerField = httpURLConnection2.getHeaderField("Location");
                        String headerField2 = httpURLConnection2.getHeaderField("Set-Cookie");
                        httpURLConnection2.disconnect();
                        if (TextUtils.isEmpty(headerField)) {
                            break;
                        }
                        URL url2 = new URL(url, headerField);
                        if (!url.getHost().equalsIgnoreCase(url2.getHost())) {
                            str2 = null;
                        } else if (headerField2 != null) {
                            str2 = headerField2;
                        }
                        httpURLConnection = httpURLConnection2;
                        url = url2;
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        boolean z3 = th instanceof SocketTimeoutException ? false : false;
                        pj4.g(th, true);
                        InputStream inputStream = null;
                        httpURLConnection2 = httpURLConnection;
                        if (!z3) {
                        }
                        if (!z2) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }

    public static String d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = r0.matcher(str);
                String group = matcher.find() ? matcher.group(1) : null;
                if (group != null) {
                    return group;
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = p0.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private View getControlView() {
        return this.j0;
    }

    private View getProgressView() {
        return this.e0;
    }

    public final void b() {
        this.a.l0();
        AsyncTask asyncTask = this.V;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.V = null;
        }
        this.b.stopLoading();
    }

    public final boolean f() {
        return this.b0 || this.d0;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(String str, TLRPC.Photo photo, Object obj, String str2, boolean z) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        AsyncTask asyncTask;
        rjd rjdVar;
        AnimatorSet animatorSet;
        String d = d(str);
        if (d == null) {
            d = d(str2);
        }
        this.S = -1;
        if (d != null || str == null) {
            str3 = null;
            str4 = null;
        } else {
            if (!str.endsWith(".mp4")) {
                try {
                    if (str2 != null) {
                        try {
                            Uri parse = Uri.parse(str2);
                            String queryParameter = parse.getQueryParameter("t");
                            if (queryParameter == null) {
                                queryParameter = parse.getQueryParameter("time_continue");
                            }
                            if (queryParameter != null) {
                                if (queryParameter.contains("m")) {
                                    String[] split = queryParameter.split("m");
                                    this.S = (Utilities.z(split[0]).intValue() * 60) + Utilities.z(split[1]).intValue();
                                } else {
                                    this.S = Utilities.z(queryParameter).intValue();
                                }
                            }
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                    }
                    Matcher matcher = p0.matcher(str);
                    String group = matcher.find() ? matcher.group(1) : null;
                    if (group == null) {
                        group = null;
                    }
                    str4 = group;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    str4 = null;
                }
                if (str4 == null) {
                    try {
                        Matcher matcher2 = q0.matcher(str);
                        String group2 = matcher2.find() ? matcher2.group(3) : null;
                        if (group2 == null) {
                            group2 = null;
                        }
                        str8 = group2;
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                    }
                    if (str8 == null) {
                        try {
                            Matcher matcher3 = s0.matcher(str);
                            String group3 = matcher3.find() ? matcher3.group(1) : null;
                            if (group3 == null) {
                                group3 = null;
                            }
                            str7 = group3;
                        } catch (Exception e4) {
                            pj4.g(e4, true);
                        }
                        if (str7 == null) {
                            try {
                                Matcher matcher4 = t0.matcher(str);
                                String group4 = matcher4.find() ? matcher4.group(1) : null;
                                if (group4 == null) {
                                    group4 = null;
                                }
                                str6 = group4;
                            } catch (Exception e5) {
                                pj4.g(e5, true);
                            }
                            if (str6 == null) {
                                try {
                                    Matcher matcher5 = u0.matcher(str);
                                    String group5 = matcher5.find() ? matcher5.group(1) : null;
                                    if (group5 == null) {
                                        group5 = null;
                                    }
                                    str5 = group5;
                                } catch (Exception e6) {
                                    pj4.g(e6, true);
                                }
                                if (str5 == null) {
                                    try {
                                        Matcher matcher6 = r0.matcher(str);
                                        String group6 = matcher6.find() ? matcher6.group(1) : null;
                                        if (group6 != null) {
                                            d = group6;
                                        }
                                    } catch (Exception e7) {
                                        pj4.g(e7, true);
                                    }
                                }
                                str3 = null;
                                this.x = false;
                                this.c0 = false;
                                this.s = z;
                                this.y = null;
                                this.I = null;
                                b();
                                this.Q = false;
                                this.R = 1.0f;
                                asyncTask = this.V;
                                if (asyncTask != null) {
                                    asyncTask.cancel(true);
                                    this.V = null;
                                }
                                k();
                                o();
                                m();
                                n();
                                rjdVar = this.j0;
                                if (photo == null) {
                                    TLRPC.PhotoSize x = kj4.x(photo.sizes, 80, true, null, false);
                                    if (x != null) {
                                        rjdVar.a.Y(null, null, qy5.i(x, photo), "80_80_b", null, 0L, null, obj, 1);
                                        this.T = true;
                                    }
                                } else {
                                    this.T = false;
                                }
                                animatorSet = this.i0;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    this.i0 = null;
                                }
                                rjdVar.c(0);
                                if (str4 != null) {
                                    this.K = str4;
                                    str4 = null;
                                }
                                if (str3 == null) {
                                    this.x = true;
                                    this.y = str3;
                                    this.H = "other";
                                    if (this.s) {
                                        i();
                                    }
                                    j(false, false);
                                    rjdVar.d(true, true);
                                } else {
                                    if (str4 != null) {
                                        ujd ujdVar = new ujd(this, str4);
                                        ujdVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.V = ujdVar;
                                    } else if (str8 != null) {
                                        pjd pjdVar = new pjd(this, str8, (byte) 4);
                                        pjdVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.V = pjdVar;
                                    } else if (d != null) {
                                        pjd pjdVar2 = new pjd(this, d, (byte) 1);
                                        pjdVar2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.V = pjdVar2;
                                        this.L = true;
                                    } else if (str7 != null) {
                                        pjd pjdVar3 = new pjd(this, str7, (byte) 0);
                                        pjdVar3.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.V = pjdVar3;
                                    } else if (str6 != null) {
                                        pjd pjdVar4 = new pjd(this, str, (byte) 2);
                                        pjdVar4.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.V = pjdVar4;
                                    } else if (str5 != null) {
                                        pjd pjdVar5 = new pjd(this, str5, (byte) 3);
                                        pjdVar5.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                        this.V = pjdVar5;
                                        this.L = true;
                                    }
                                    rjdVar.d(false, false);
                                    j(true, false);
                                }
                                if (str4 != null && str8 == null && d == null && str7 == null && str3 == null && str6 == null && str5 == null) {
                                    rjdVar.setVisibility(8);
                                    return false;
                                }
                                rjdVar.setVisibility(0);
                                return true;
                            }
                            str5 = null;
                            if (str5 == null) {
                            }
                            str3 = null;
                            this.x = false;
                            this.c0 = false;
                            this.s = z;
                            this.y = null;
                            this.I = null;
                            b();
                            this.Q = false;
                            this.R = 1.0f;
                            asyncTask = this.V;
                            if (asyncTask != null) {
                            }
                            k();
                            o();
                            m();
                            n();
                            rjdVar = this.j0;
                            if (photo == null) {
                            }
                            animatorSet = this.i0;
                            if (animatorSet != null) {
                            }
                            rjdVar.c(0);
                            if (str4 != null) {
                            }
                            if (str3 == null) {
                            }
                            if (str4 != null) {
                            }
                            rjdVar.setVisibility(0);
                            return true;
                        }
                        str6 = null;
                        if (str6 == null) {
                        }
                        str5 = null;
                        if (str5 == null) {
                        }
                        str3 = null;
                        this.x = false;
                        this.c0 = false;
                        this.s = z;
                        this.y = null;
                        this.I = null;
                        b();
                        this.Q = false;
                        this.R = 1.0f;
                        asyncTask = this.V;
                        if (asyncTask != null) {
                        }
                        k();
                        o();
                        m();
                        n();
                        rjdVar = this.j0;
                        if (photo == null) {
                        }
                        animatorSet = this.i0;
                        if (animatorSet != null) {
                        }
                        rjdVar.c(0);
                        if (str4 != null) {
                        }
                        if (str3 == null) {
                        }
                        if (str4 != null) {
                        }
                        rjdVar.setVisibility(0);
                        return true;
                    }
                    str7 = null;
                    if (str7 == null) {
                    }
                    str6 = null;
                    if (str6 == null) {
                    }
                    str5 = null;
                    if (str5 == null) {
                    }
                    str3 = null;
                    this.x = false;
                    this.c0 = false;
                    this.s = z;
                    this.y = null;
                    this.I = null;
                    b();
                    this.Q = false;
                    this.R = 1.0f;
                    asyncTask = this.V;
                    if (asyncTask != null) {
                    }
                    k();
                    o();
                    m();
                    n();
                    rjdVar = this.j0;
                    if (photo == null) {
                    }
                    animatorSet = this.i0;
                    if (animatorSet != null) {
                    }
                    rjdVar.c(0);
                    if (str4 != null) {
                    }
                    if (str3 == null) {
                    }
                    if (str4 != null) {
                    }
                    rjdVar.setVisibility(0);
                    return true;
                }
                str8 = null;
                if (str8 == null) {
                }
                str7 = null;
                if (str7 == null) {
                }
                str6 = null;
                if (str6 == null) {
                }
                str5 = null;
                if (str5 == null) {
                }
                str3 = null;
                this.x = false;
                this.c0 = false;
                this.s = z;
                this.y = null;
                this.I = null;
                b();
                this.Q = false;
                this.R = 1.0f;
                asyncTask = this.V;
                if (asyncTask != null) {
                }
                k();
                o();
                m();
                n();
                rjdVar = this.j0;
                if (photo == null) {
                }
                animatorSet = this.i0;
                if (animatorSet != null) {
                }
                rjdVar.c(0);
                if (str4 != null) {
                }
                if (str3 == null) {
                }
                if (str4 != null) {
                }
                rjdVar.setVisibility(0);
                return true;
            }
            str3 = str;
            str4 = null;
        }
        str8 = str4;
        str7 = str8;
        str6 = str7;
        str5 = str6;
        this.x = false;
        this.c0 = false;
        this.s = z;
        this.y = null;
        this.I = null;
        b();
        this.Q = false;
        this.R = 1.0f;
        asyncTask = this.V;
        if (asyncTask != null) {
        }
        k();
        o();
        m();
        n();
        rjdVar = this.j0;
        if (photo == null) {
        }
        animatorSet = this.i0;
        if (animatorSet != null) {
        }
        rjdVar.c(0);
        if (str4 != null) {
        }
        if (str3 == null) {
        }
        if (str4 != null) {
        }
        rjdVar.setVisibility(0);
        return true;
    }

    public View getAspectRatioView() {
        return this.c;
    }

    public View getControlsView() {
        return this.j0;
    }

    public ImageView getTextureImageView() {
        return this.e;
    }

    public TextureView getTextureView() {
        return this.d;
    }

    public String getYoutubeId() {
        return this.K;
    }

    public final void h() {
        rjd rjdVar = this.j0;
        if (rjdVar.getParent() != this) {
            rjdVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.I;
            b0d b0dVar = this.a;
            if (str2 != null) {
                b0dVar.k0(Uri.parse(str), this.H, Uri.parse(this.I), this.J);
            } else {
                b0dVar.i0(Uri.parse(str), this.H);
            }
            b0dVar.t0(this.s);
            long U = b0dVar.U();
            rjd rjdVar = this.j0;
            if (U != -9223372036854775807L) {
                rjdVar.b((int) (b0dVar.U() / 1000));
            } else {
                rjdVar.b(0);
            }
            k();
            o();
            m();
            rjdVar.invalidate();
            if (this.S != -1) {
                b0dVar.p0(r8 * 1000, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.e0;
        if (!z2) {
            radialProgressView.setAlpha(z ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet = this.i0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.i0 = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, "alpha", z ? 1.0f : 0.0f));
        this.i0.setDuration(150L);
        this.i0.addListener(new n7d(this, (byte) 10));
        this.i0.start();
    }

    public final void k() {
        vc4 vc4Var = this.a.d;
        ImageView imageView = this.f0;
        if (vc4Var == null || this.b0) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        if (this.a0) {
            imageView.setImageResource(R.drawable.ic_outfullscreen);
            imageView.setLayoutParams(zdf.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
        } else {
            imageView.setImageResource(R.drawable.ic_gofullscreen);
            imageView.setLayoutParams(zdf.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        }
    }

    public final void l(boolean z) {
        ViewGroup viewGroup;
        TextureView textureView = this.d;
        if (textureView == null) {
            return;
        }
        k();
        ViewGroup viewGroup2 = this.f;
        nr8 nr8Var = this.c;
        if (viewGroup2 != null) {
            if (this.a0) {
                ViewGroup viewGroup3 = (ViewGroup) nr8Var.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(nr8Var);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) nr8Var.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(nr8Var);
                    }
                    addView(nr8Var, 0);
                }
            }
            this.w.b(this.j0, this.a0, nr8Var.getAspectRatio(), nr8Var.getVideoRotation(), z);
            return;
        }
        this.W = true;
        if (!this.a0) {
            if (viewGroup2 != null) {
                viewGroup2.addView(textureView);
            } else {
                nr8Var.addView(textureView);
            }
        }
        boolean z2 = this.a0;
        rjd rjdVar = this.j0;
        if (z2) {
            ViewGroup viewGroup5 = (ViewGroup) rjdVar.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(rjdVar);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) rjdVar.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(rjdVar);
                }
                if (viewGroup2 != null) {
                    viewGroup2.addView(rjdVar);
                } else {
                    addView(rjdVar, 1);
                }
            }
        }
        TextureView b = this.w.b(this.j0, this.a0, nr8Var.getAspectRatio(), nr8Var.getVideoRotation(), z);
        this.n = b;
        b.setVisibility(4);
        if (this.a0 && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
            viewGroup.removeView(textureView);
        }
        int i = rjd.M;
        rjdVar.a();
    }

    public final void m() {
        ImageView imageView = this.h0;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(this.b0 ? R.drawable.ic_goinline : R.drawable.ic_outinline);
        imageView.setVisibility(this.a.d != null ? 0 : 8);
        if (this.b0) {
            imageView.setLayoutParams(zdf.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(zdf.e(56, 50, 53));
        }
    }

    public final void n() {
        rjd rjdVar = this.j0;
        int i = rjd.M;
        rjdVar.a();
        cm.r(this.m0);
        if (this.a.c0()) {
            this.g0.setImageResource(this.b0 ? R.drawable.ic_pauseinline : R.drawable.ic_pause);
            cm.g3(this.m0, 500L);
            if (this.N) {
                return;
            }
            AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            this.N = true;
            audioManager.requestAudioFocus(this, 3, 1);
            return;
        }
        boolean z = this.c0;
        ImageView imageView = this.g0;
        boolean z2 = this.b0;
        if (z) {
            imageView.setImageResource(z2 ? R.drawable.ic_againinline : R.drawable.ic_again);
        } else {
            imageView.setImageResource(z2 ? R.drawable.ic_playinline : R.drawable.ic_play);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        cm.f3(new pvc(this, i, (byte) 8));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(10.0f), this.U);
    }

    @Override // zzc
    public final void onError(b0d b0dVar, Exception exc) {
        pj4.g(exc, true);
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        nr8 nr8Var = this.c;
        int measuredWidth = (i5 - nr8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - cm.M(10.0f)) - nr8Var.getMeasuredHeight()) / 2;
        nr8Var.layout(measuredWidth, M, nr8Var.getMeasuredWidth() + measuredWidth, nr8Var.getMeasuredHeight() + M);
        rjd rjdVar = this.j0;
        if (rjdVar.getParent() == this) {
            rjdVar.layout(0, 0, rjdVar.getMeasuredWidth(), rjdVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.e0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        rjdVar.a.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(10.0f));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - cm.M(10.0f), TLObject.FLAG_30));
        rjd rjdVar = this.j0;
        if (rjdVar.getParent() == this) {
            rjdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        this.e0.measure(View.MeasureSpec.makeMeasureSpec(cm.M(44.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(44.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }

    @Override // zzc
    public final void onRenderedFirstFrame() {
        this.Q = true;
        this.P = System.currentTimeMillis();
        this.j0.invalidate();
    }

    @Override // zzc
    public final void onStateChanged(boolean z, int i) {
        rjd rjdVar = this.j0;
        b0d b0dVar = this.a;
        if (i != 2) {
            if (b0dVar.U() != -9223372036854775807L) {
                rjdVar.b((int) (b0dVar.U() / 1000));
            } else {
                rjdVar.b(0);
            }
        }
        sjd sjdVar = this.w;
        if (i == 4 || i == 1 || !b0dVar.c0()) {
            sjdVar.g(this, false);
        } else {
            sjdVar.g(this, true);
        }
        if (b0dVar.c0() && i != 4) {
            n();
            return;
        }
        if (i == 4) {
            this.c0 = true;
            b0dVar.f0();
            b0dVar.p0(0L, false);
            n();
            rjdVar.d(true, true);
        }
    }

    @Override // zzc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.W) {
            this.W = false;
            if (this.a0 || this.b0) {
                if (this.b0) {
                    this.r = (byte) 1;
                }
                this.n.setSurfaceTexture(surfaceTexture);
                this.n.setSurfaceTextureListener(this.n0);
                this.n.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override // zzc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (this.r == 2) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(4);
                imageView.setImageDrawable(null);
                Bitmap bitmap = this.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.h = null;
                }
            }
            this.d0 = false;
            int i = this.k0;
            int i2 = this.l0;
            this.c.getVideoRotation();
            this.w.f(this.j0, false, i, i2, this.M);
            this.r = (byte) 0;
        }
    }

    @Override // zzc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        nr8 nr8Var = this.c;
        if (nr8Var != null) {
            float f2 = i * f;
            this.k0 = (int) f2;
            this.l0 = i2;
            float f3 = i2 == 0 ? 1.0f : f2 / i2;
            nr8Var.a(f3, 0);
            if (this.a0) {
                this.w.d(f3);
            }
        }
    }

    @Override // zzc
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    public final void o() {
    }

    @Override // zzc
    public final void onSeekFinished(pk pkVar) {
    }

    @Override // zzc
    public final void onSeekStarted(pk pkVar) {
    }
}
