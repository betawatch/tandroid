// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zna {
    public final aoa a;

    public zna(Context context, ShortcutInfo shortcutInfo) {
        ga8[] ga8VarArr;
        String string;
        aoa aoaVar = new aoa();
        this.a = aoaVar;
        aoaVar.a = context;
        aoaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        aoaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        aoaVar.d = shortcutInfo.getActivity();
        aoaVar.e = shortcutInfo.getShortLabel();
        aoaVar.f = shortcutInfo.getLongLabel();
        aoaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        aoaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        ig6 ig6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            ga8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            ga8VarArr = new ga8[i];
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
                ga8 ga8Var = new ga8();
                ga8Var.a = string2;
                ga8Var.b = null;
                ga8Var.c = string3;
                ga8Var.d = string4;
                ga8Var.e = z;
                ga8Var.f = z2;
                ga8VarArr[i2] = ga8Var;
                i2 = i3;
            }
        }
        aoaVar.i = ga8VarArr;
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
        aoa aoaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                ig6Var = new ig6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            w0f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                wd6.i("id cannot be empty");
                throw null;
            }
            ig6Var = new ig6(id);
        }
        aoaVar2.k = ig6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final aoa a() {
        aoa aoaVar = this.a;
        if (TextUtils.isEmpty(aoaVar.e)) {
            wd6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = aoaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return aoaVar;
        }
        wd6.i("Shortcut must have an intent");
        return null;
    }
}
