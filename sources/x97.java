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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x97 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        nyc nycVar;
        ba7 b = b();
        if (b == null) {
            return;
        }
        Bundle p = swc.p(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    ka7 ka7Var = b.c;
                    uw5 a = ka7Var.a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                    synchronized (ka7Var.a) {
                        try {
                            nycVar = ka7Var.d;
                        } finally {
                        }
                    }
                    if (nycVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(nycVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (p != null) {
                    ((y97) this.b).c((l57) iff.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), l57.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (p != null) {
                    ((y97) this.b).d((l57) iff.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), l57.CREATOR), p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (p != null) {
                    ((y97) this.b).E((l57) iff.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), l57.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && p != null) {
                    int i = p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    ja7 ja7Var = (i < 0 || i >= arrayList.size()) ? null : (ja7) arrayList.get(i);
                    if (ja7Var != null) {
                        ((y97) this.b).E(ja7Var.a);
                    }
                }
            } else {
                ((y97) this.b).e(str, p, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            b2e.d("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(z97 z97Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = z97Var.a;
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
        z97Var.e(new nb7(str, -1, -1));
    }

    public static void e(ba7 ba7Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = ba7Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                b2e.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        ba7Var.d(new mb7(str, -1, -1));
    }

    public final z97 a() {
        z97 z97Var;
        synchronized (((y97) this.b).b) {
            z97Var = (z97) ((y97) this.b).d.get();
        }
        if (z97Var == null || ((y97) this.b) != z97Var.b()) {
            return null;
        }
        return z97Var;
    }

    public final ba7 b() {
        ba7 ba7Var;
        synchronized (((y97) this.b).b) {
            ba7Var = (ba7) ((y97) this.b).d.get();
        }
        if (ba7Var == null || ((y97) this.b) != ba7Var.b()) {
            return null;
        }
        return ba7Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        nyc nycVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            vw5 a2 = mediaSessionCompat$Token.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                            synchronized (mediaSessionCompat$Token.a) {
                                try {
                                    nycVar = mediaSessionCompat$Token.d;
                                } finally {
                                }
                            }
                            if (nycVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(nycVar));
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
                y97 y97Var = (y97) obj;
                ba7 b2 = b();
                if (b2 != null) {
                    Bundle p = swc.p(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (p != null) {
                                y97Var.v((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), swc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            y97Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (p != null) {
                                y97Var.x(p.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), swc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (p != null) {
                                y97Var.A(p.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), swc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (p != null) {
                                y97Var.D((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), swc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (p != null) {
                                p.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (p != null) {
                                y97Var.M(p.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (p != null) {
                                y97Var.P(p.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (p != null) {
                                pj9 pj9Var = (pj9) iff.a(p.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), pj9.CREATOR);
                                swc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                y97Var.L(pj9Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            y97Var.g(str, p);
                        } else if (p != null) {
                            y97Var.J(p.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused) {
                        b2e.d("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
            default:
                y97 y97Var2 = (y97) obj;
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            ma7.C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                ma7.C(bundle2);
                                y97Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                ma7.C(bundle3);
                                y97Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                ma7.C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                y97Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                y97Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                ma7.C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                y97Var2.f(str);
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
                ba7 b = b();
                if (b != null) {
                    e(b);
                    ((y97) this.b).h();
                    b.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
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
                ba7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((y97) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((y97) obj).i(intent);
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
                ba7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((y97) obj).k();
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    ((y97) obj).k();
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
                ba7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((y97) obj).n();
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    ((y97) obj).n();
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
                ba7 b2 = b();
                if (b2 != null) {
                    Bundle p = swc.p(bundle);
                    e(b2);
                    ((y97) obj).q(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
                    d(a);
                    ((y97) obj).q(str, bundle);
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
                ba7 b2 = b();
                if (b2 != null) {
                    Bundle p = swc.p(bundle);
                    e(b2);
                    ((y97) obj).u(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
                    d(a);
                    ((y97) obj).t(str);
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
                ba7 b = b();
                if (b != null) {
                    Bundle p = swc.p(bundle);
                    e(b);
                    ((y97) this.b).v(uri, p);
                    b.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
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
                ba7 b = b();
                if (b != null) {
                    e(b);
                    ((y97) this.b).w();
                    b.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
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
                ba7 b2 = b();
                if (b2 != null) {
                    Bundle p = swc.p(bundle);
                    e(b2);
                    ((y97) obj).x(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
                    d(a);
                    ((y97) obj).x(str, bundle);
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
                ba7 b2 = b();
                if (b2 != null) {
                    Bundle p = swc.p(bundle);
                    e(b2);
                    ((y97) obj).A(str, p);
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
                    d(a);
                    ((y97) obj).A(str, bundle);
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
                ba7 b = b();
                if (b != null) {
                    Bundle p = swc.p(bundle);
                    e(b);
                    ((y97) this.b).D(uri, p);
                    b.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    ma7.C(bundle);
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
                ba7 b = b();
                if (b != null) {
                    e(b);
                    ((y97) this.b).F();
                    b.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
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
                ba7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((y97) obj).G(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    ((y97) obj).G(j);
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
                ba7 b = b();
                if (b != null) {
                    e(b);
                    ((y97) this.b).J(f);
                    b.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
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
        pj9 pj9Var;
        pj9 pj9Var2;
        RatingCompat ratingCompat;
        float f;
        switch (this.a) {
            case 0:
                ba7 b = b();
                if (b != null) {
                    e(b);
                    y97 y97Var = (y97) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    pj9Var = new pj9(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    pj9Var.getClass();
                                    pj9Var.c = rating;
                                    break;
                                case 2:
                                    pj9Var2 = new pj9(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    pj9Var = pj9Var2;
                                    pj9Var.getClass();
                                    pj9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    pj9Var = pj9.d(rating.getStarRating(), ratingStyle);
                                    pj9Var.getClass();
                                    pj9Var.c = rating;
                                    break;
                                case 6:
                                    pj9Var = pj9.c(rating.getPercentRating());
                                    pj9Var.getClass();
                                    pj9Var.c = rating;
                                    break;
                            }
                            y97Var.K(pj9Var);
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
                                    pj9Var2 = new pj9(ratingStyle, -1.0f);
                                    pj9Var = pj9Var2;
                                    break;
                                default:
                                    pj9Var = null;
                                    break;
                            }
                            pj9Var.getClass();
                            pj9Var.c = rating;
                            y97Var.K(pj9Var);
                            b.d(null);
                        }
                    }
                    pj9Var = null;
                    y97Var.K(pj9Var);
                    b.d(null);
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = oj9.b(rating);
                        if (oj9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, oj9.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, oj9.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = oj9.c(rating);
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
                                    float a2 = oj9.a(rating);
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
                ba7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((y97) obj).S();
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    ((y97) obj).S();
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
                ba7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((y97) obj).V();
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    ((y97) obj).V();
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
                ba7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((y97) obj).Y(j);
                    b2.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    ((y97) obj).Y(j);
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
                ba7 b = b();
                if (b != null) {
                    e(b);
                    ((y97) this.b).b0();
                    b.d(null);
                    break;
                }
                break;
            default:
                z97 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    break;
                }
                break;
        }
    }
}
