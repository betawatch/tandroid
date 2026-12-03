// default package

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class y07 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y07(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        akc akcVar;
        c17 b = b();
        if (b == null) {
            return;
        }
        Bundle o = gic.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    l17 l17Var = b.c;
                    ho5 a = l17Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                    synchronized (l17Var.a) {
                        try {
                            akcVar = l17Var.d;
                        } finally {
                        }
                    }
                    if (akcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(akcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((z07) this.b).c((jw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), jw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((z07) this.b).d((jw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), jw6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((z07) this.b).E((jw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), jw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    k17 k17Var = (i < 0 || i >= arrayList.size()) ? null : (k17) arrayList.get(i);
                    if (k17Var != null) {
                        ((z07) this.b).E(k17Var.a);
                    }
                }
            } else {
                ((z07) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            amd.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(a17 a17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = a17Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        a17Var.e(new o27(str, -1, -1));
    }

    public static void e(c17 c17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = c17Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                amd.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        c17Var.d(new n27(str, -1, -1));
    }

    public final a17 a() {
        a17 a17Var;
        synchronized (((z07) this.b).b) {
            a17Var = (a17) ((z07) this.b).d.get();
        }
        if (a17Var == null || ((z07) this.b) != a17Var.b()) {
            return null;
        }
        return a17Var;
    }

    public final c17 b() {
        c17 c17Var;
        synchronized (((z07) this.b).b) {
            c17Var = (c17) ((z07) this.b).d.get();
        }
        if (c17Var == null || ((z07) this.b) != c17Var.b()) {
            return null;
        }
        return c17Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        akc akcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            io5 a2 = mediaSessionCompat$Token.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                            synchronized (mediaSessionCompat$Token.a) {
                                try {
                                    akcVar = mediaSessionCompat$Token.d;
                                } finally {
                                }
                            }
                            if (akcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(akcVar));
                                bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                            }
                            resultReceiver.send(0, bundle2);
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                            bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT") && a.g != null && (i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1)) >= 0 && i < a.g.size()) {
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z07 z07Var = (z07) obj;
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                z07Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            z07Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                z07Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                z07Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                z07Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                z07Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                z07Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                d89 d89Var = (d89) yye.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), d89.CREATOR);
                                gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                z07Var.L(d89Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            z07Var.g(str, o);
                        } else if (o != null) {
                            z07Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        amd.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
            default:
                z07 z07Var2 = (z07) obj;
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            n17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                n17.E(bundle2);
                                z07Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                n17.E(bundle3);
                                z07Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                n17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                z07Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                z07Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                n17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                z07Var2.f(str);
                            }
                        }
                    } catch (BadParcelableException unused2) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).h();
                    b.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((z07) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((z07) obj).i(intent);
                    a.e(null);
                    if (i2 || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).k();
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).k();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).n();
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).n();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).q(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).q(str, bundle);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).u(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).t(str);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    Bundle o = gic.o(bundle);
                    e(b);
                    ((z07) this.b).v(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).w();
                    b.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).x(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).x(str, bundle);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).A(str, o);
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).A(str, bundle);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    Bundle o = gic.o(bundle);
                    e(b);
                    ((z07) this.b).D(uri, o);
                    b.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).F();
                    b.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).G(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).G(j);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f) {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).J(f);
                    b.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        d89 d89Var;
        d89 d89Var2;
        RatingCompat ratingCompat;
        float f;
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    z07 z07Var = (z07) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    d89Var = new d89(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                                case 2:
                                    d89Var2 = new d89(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    d89Var = d89Var2;
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    d89Var = d89.d(rating.getStarRating(), ratingStyle);
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                                case 6:
                                    d89Var = d89.c(rating.getPercentRating());
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                            }
                            z07Var.K(d89Var);
                            b.d(null);
                            break;
                        } else {
                            switch (ratingStyle) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    d89Var2 = new d89(ratingStyle, -1.0f);
                                    d89Var = d89Var2;
                                    break;
                                default:
                                    d89Var = null;
                                    break;
                            }
                            d89Var.getClass();
                            d89Var.c = rating;
                            z07Var.K(d89Var);
                            b.d(null);
                        }
                    }
                    d89Var = null;
                    z07Var.K(d89Var);
                    b.d(null);
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = c89.b(rating);
                        if (c89.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, c89.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, c89.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = c89.c(rating);
                                    if (b2 == 3) {
                                        f = 3.0f;
                                    } else if (b2 == 4) {
                                        f = 4.0f;
                                    } else if (b2 != 5) {
                                        Log.e("Rating", "Invalid rating style (" + b2 + ") for a star rating");
                                        break;
                                    } else {
                                        f = 5.0f;
                                    }
                                    if (c >= 0.0f && c <= f) {
                                        ratingCompat = new RatingCompat(b2, c);
                                        ratingCompat.getClass();
                                        break;
                                    } else {
                                        Log.e("Rating", "Trying to set out of range star-based rating");
                                        break;
                                    }
                                case 6:
                                    float a2 = c89.a(rating);
                                    if (a2 >= 0.0f && a2 <= 100.0f) {
                                        ratingCompat = new RatingCompat(6, a2);
                                        ratingCompat.getClass();
                                        break;
                                    } else {
                                        Log.e("Rating", "Invalid percentage-based rating value");
                                        break;
                                    }
                                    break;
                            }
                            ratingCompat = null;
                            ratingCompat.getClass();
                        } else {
                            switch (b2) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    ratingCompat = new RatingCompat(b2, -1.0f);
                                    break;
                                default:
                                    ratingCompat = null;
                                    break;
                            }
                            ratingCompat.getClass();
                        }
                    }
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).S();
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).S();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).V();
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).V();
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).Y(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).Y(j);
                    a.e(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).b0();
                    b.d(null);
                    break;
                }
                break;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }
}
