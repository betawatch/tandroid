// default package

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class w36 {
    public static final /* synthetic */ int a = 0;

    static {
        jq5.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
    }

    public static long a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                ld6.l(dja.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static zu6 b(xu6 xu6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        kg4 kg4Var = new kg4((byte) 18);
        kg4Var.h0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = xu6Var.a;
        Bundle bundle = xu6Var.K;
        Integer num = xu6Var.q;
        Uri uri2 = xu6Var.n;
        if (charSequence != null) {
            kg4Var.i0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = xu6Var.e;
        if (charSequence2 != null) {
            kg4Var.i0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = xu6Var.f;
        if (charSequence3 != null) {
            kg4Var.i0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = xu6Var.g;
        if (charSequence4 != null) {
            kg4Var.i0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = xu6Var.b;
        if (charSequence5 != null) {
            kg4Var.i0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = xu6Var.c;
        if (charSequence6 != null) {
            kg4Var.i0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = xu6Var.d;
        if (charSequence7 != null) {
            kg4Var.i0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (xu6Var.u != null) {
            kg4Var.e0(r7.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = xu6Var.A;
        if (charSequence8 != null) {
            kg4Var.i0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = xu6Var.B;
        if (charSequence9 != null) {
            kg4Var.i0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            kg4Var.h0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            kg4Var.h0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            kg4Var.h0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            kg4Var.h0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            kg4Var.d0("android.media.metadata.DISPLAY_ICON", bitmap);
            kg4Var.d0("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            kg4Var.e0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = xu6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        kg4Var.e0(j, "android.media.metadata.DURATION");
        g49 d = d(xu6Var.i);
        if (d != null) {
            kg4Var.g0("android.media.metadata.USER_RATING", d);
        }
        g49 d2 = d(xu6Var.j);
        if (d2 != null) {
            kg4Var.g0("android.media.metadata.RATING", d2);
        }
        if (xu6Var.J != null) {
            kg4Var.e0(r6.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    kg4Var.i0((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    kg4Var.e0(((Number) obj).longValue(), str2);
                }
            }
        }
        return new zu6((Bundle) kg4Var.a);
    }

    public static e49 c(g49 g49Var) {
        if (g49Var == null) {
            return null;
        }
        float f = g49Var.b;
        int i = g49Var.a;
        switch (i) {
            case 1:
                if (g49Var.b()) {
                    return new kh5(i == 1 && f == 1.0f);
                }
                return new kh5();
            case 2:
                if (g49Var.b()) {
                    return new jye(i == 2 && f == 1.0f);
                }
                return new jye();
            case 3:
                return g49Var.b() ? new jta(3, g49Var.a()) : new jta(3);
            case 4:
                return g49Var.b() ? new jta(4, g49Var.a()) : new jta(4);
            case 5:
                return g49Var.b() ? new jta(5, g49Var.a()) : new jta(5);
            case 6:
                if (!g49Var.b()) {
                    return new l98();
                }
                if (i != 6 || !g49Var.b()) {
                    f = -1.0f;
                }
                return new l98(f);
            default:
                return null;
        }
    }

    public static g49 d(e49 e49Var) {
        if (e49Var != null) {
            int e = e(e49Var);
            if (!e49Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new g49(e, -1.0f);
                    default:
                        return null;
                }
            }
            switch (e) {
                case 1:
                    return new g49(1, ((kh5) e49Var).c ? 1.0f : 0.0f);
                case 2:
                    return new g49(2, ((jye) e49Var).c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return g49.d(((jta) e49Var).c, e);
                case 6:
                    return g49.c(((l98) e49Var).b);
            }
        }
        return null;
    }

    public static int e(e49 e49Var) {
        if (e49Var instanceof kh5) {
            return 1;
        }
        if (e49Var instanceof jye) {
            return 2;
        }
        if (!(e49Var instanceof jta)) {
            return e49Var instanceof l98 ? 6 : 0;
        }
        int i = ((jta) e49Var).b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }
}
