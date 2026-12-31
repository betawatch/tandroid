// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vma {
    public final wma a;

    public vma(Context context, ShortcutInfo shortcutInfo) {
        kc8[] kc8VarArr;
        String string;
        wma wmaVar = new wma();
        this.a = wmaVar;
        wmaVar.a = context;
        wmaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        wmaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        wmaVar.d = shortcutInfo.getActivity();
        wmaVar.e = shortcutInfo.getShortLabel();
        wmaVar.f = shortcutInfo.getLongLabel();
        wmaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        wmaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        zh6 zh6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            kc8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            kc8VarArr = new kc8[i];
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
                kc8 kc8Var = new kc8();
                kc8Var.a = string2;
                kc8Var.b = null;
                kc8Var.c = string3;
                kc8Var.d = string4;
                kc8Var.e = z;
                kc8Var.f = z2;
                kc8VarArr[i2] = kc8Var;
                i2 = i3;
            }
        }
        wmaVar.i = kc8VarArr;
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
        wma wmaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                zh6Var = new zh6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            e7i.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                qf6.j("id cannot be empty");
                throw null;
            }
            zh6Var = new zh6(id);
        }
        wmaVar2.k = zh6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final wma a() {
        wma wmaVar = this.a;
        if (TextUtils.isEmpty(wmaVar.e)) {
            qf6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = wmaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return wmaVar;
        }
        qf6.j("Shortcut must have an intent");
        return null;
    }
}
