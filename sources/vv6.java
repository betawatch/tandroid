// default package

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.Rating;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vv6 {
    public final Bundle a;

    public vv6(Bundle bundle) {
        this.a = new Bundle(bundle);
    }

    public static boolean f(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static String m(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public final boolean a(String str) {
        String e = e(str);
        return "1".equals(e) || Boolean.parseBoolean(e);
    }

    public final Integer b(String str) {
        String e = e(str);
        if (TextUtils.isEmpty(e)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(e));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m(str) + "(" + e + ") into an int");
            return null;
        }
    }

    public final JSONArray c(String str) {
        String e = e(str);
        if (TextUtils.isEmpty(e)) {
            return null;
        }
        try {
            return new JSONArray(e);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m(str) + ": " + e + ", falling back to default");
            return null;
        }
    }

    public final String d(Resources resources, String str, String str2) {
        String[] strArr;
        String e = e(str2);
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        String e2 = e(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(e2)) {
            return null;
        }
        int identifier = resources.getIdentifier(e2, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", m(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray c = c(str2.concat("_loc_args"));
        if (c == null) {
            strArr = null;
        } else {
            int length = c.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = c.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e3) {
            Log.w("NotificationParams", "Missing format argument for " + m(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e3);
            return null;
        }
    }

    public final String e(String str) {
        Bundle bundle = this.a;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String replace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    public final Bundle g() {
        Bundle bundle = this.a;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public final void h(String str, Bitmap bitmap) {
        Integer num = (Integer) wv6.c.get(str);
        if (num == null || num.intValue() == 2) {
            this.a.putParcelable(str, bitmap);
        } else {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void i(long j, String str) {
        Integer num = (Integer) wv6.c.get(str);
        if (num == null || num.intValue() == 0) {
            this.a.putLong(str, j);
        } else {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a long"));
        }
    }

    public final void j(String str, i69 i69Var) {
        Rating rating;
        float f = i69Var.b;
        Integer num = (Integer) wv6.c.get(str);
        if (num != null && num.intValue() != 3) {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Rating rating2 = i69Var.c;
        if (rating2 == null) {
            boolean b = i69Var.b();
            int i = i69Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        i69Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        i69Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, i69Var.a());
                        i69Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !i69Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        i69Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                this.a.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            i69Var.c = rating2;
        }
        rating = rating2;
        this.a.putParcelable(str, rating);
    }

    public final void k(String str, String str2) {
        Integer num = (Integer) wv6.c.get(str);
        if (num == null || num.intValue() == 1) {
            this.a.putCharSequence(str, str2);
        } else {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void l(CharSequence charSequence, String str) {
        Integer num = (Integer) wv6.c.get(str);
        if (num == null || num.intValue() == 1) {
            this.a.putCharSequence(str, charSequence);
        } else {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public vv6() {
        this.a = new Bundle();
    }
}
