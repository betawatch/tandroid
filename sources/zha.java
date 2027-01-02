// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zha {
    public final aia a;

    public zha(Context context, ShortcutInfo shortcutInfo) {
        t98[] t98VarArr;
        String string;
        aia aiaVar = new aia();
        this.a = aiaVar;
        aiaVar.a = context;
        aiaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        aiaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        aiaVar.d = shortcutInfo.getActivity();
        aiaVar.e = shortcutInfo.getShortLabel();
        aiaVar.f = shortcutInfo.getLongLabel();
        aiaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        aiaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        uf6 uf6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            t98VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            t98VarArr = new t98[i];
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
                t98 t98Var = new t98();
                t98Var.a = string2;
                t98Var.b = null;
                t98Var.c = string3;
                t98Var.d = string4;
                t98Var.e = z;
                t98Var.f = z2;
                t98VarArr[i2] = t98Var;
                i2 = i3;
            }
        }
        aiaVar.i = t98VarArr;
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
        aia aiaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                uf6Var = new uf6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            h7i.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                ld6.l("id cannot be empty");
                throw null;
            }
            uf6Var = new uf6(id);
        }
        aiaVar2.k = uf6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final aia a() {
        aia aiaVar = this.a;
        if (TextUtils.isEmpty(aiaVar.e)) {
            ld6.l("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = aiaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return aiaVar;
        }
        ld6.l("Shortcut must have an intent");
        return null;
    }
}
