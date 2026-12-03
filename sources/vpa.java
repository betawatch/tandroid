// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vpa {
    public final wpa a;

    public vpa(Context context, ShortcutInfo shortcutInfo) {
        ac8[] ac8VarArr;
        String string;
        wpa wpaVar = new wpa();
        this.a = wpaVar;
        wpaVar.a = context;
        wpaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        wpaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        wpaVar.d = shortcutInfo.getActivity();
        wpaVar.e = shortcutInfo.getShortLabel();
        wpaVar.f = shortcutInfo.getLongLabel();
        wpaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        wpaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        zh6 zh6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            ac8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            ac8VarArr = new ac8[i];
            int i2 = 0;
            while (i2 < i) {
                StringBuilder sb = new StringBuilder("extraPerson_");
                int i3 = i2 + 1;
                sb.append(i3);
                PersistableBundle persistableBundle = extras.getPersistableBundle(sb.toString());
                String string2 = persistableBundle.getString("name");
                String string3 = persistableBundle.getString("uri");
                String string4 = persistableBundle.getString("key");
                boolean z = persistableBundle.getBoolean("isBot");
                boolean z2 = persistableBundle.getBoolean("isImportant");
                ac8 ac8Var = new ac8();
                ac8Var.a = string2;
                ac8Var.b = null;
                ac8Var.c = string3;
                ac8Var.d = string4;
                ac8Var.e = z;
                ac8Var.f = z2;
                ac8VarArr[i2] = ac8Var;
                i2 = i3;
            }
        }
        wpaVar.i = ac8VarArr;
        shortcutInfo.getUserHandle();
        shortcutInfo.getLastChangedTimestamp();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            shortcutInfo.isCached();
        }
        shortcutInfo.isDynamic();
        shortcutInfo.isPinned();
        shortcutInfo.isDeclaredInManifest();
        shortcutInfo.isImmutable();
        shortcutInfo.isEnabled();
        shortcutInfo.hasKeyFieldsOnly();
        wpa wpaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                zh6Var = new zh6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            z2f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                nf6.i("id cannot be empty");
                throw null;
            }
            zh6Var = new zh6(id);
        }
        wpaVar2.k = zh6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final wpa a() {
        wpa wpaVar = this.a;
        if (TextUtils.isEmpty(wpaVar.e)) {
            nf6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = wpaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return wpaVar;
        }
        nf6.i("Shortcut must have an intent");
        return null;
    }
}
