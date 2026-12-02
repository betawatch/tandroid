// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wpa {
    public final xpa a;

    public wpa(Context context, ShortcutInfo shortcutInfo) {
        bc8[] bc8VarArr;
        String string;
        xpa xpaVar = new xpa();
        this.a = xpaVar;
        xpaVar.a = context;
        xpaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        xpaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        xpaVar.d = shortcutInfo.getActivity();
        xpaVar.e = shortcutInfo.getShortLabel();
        xpaVar.f = shortcutInfo.getLongLabel();
        xpaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        xpaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        ai6 ai6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            bc8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            bc8VarArr = new bc8[i];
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
                bc8 bc8Var = new bc8();
                bc8Var.a = string2;
                bc8Var.b = null;
                bc8Var.c = string3;
                bc8Var.d = string4;
                bc8Var.e = z;
                bc8Var.f = z2;
                bc8VarArr[i2] = bc8Var;
                i2 = i3;
            }
        }
        xpaVar.i = bc8VarArr;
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
        xpa xpaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                ai6Var = new ai6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            a3f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                of6.i("id cannot be empty");
                throw null;
            }
            ai6Var = new ai6(id);
        }
        xpaVar2.k = ai6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final xpa a() {
        xpa xpaVar = this.a;
        if (TextUtils.isEmpty(xpaVar.e)) {
            of6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = xpaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return xpaVar;
        }
        of6.i("Shortcut must have an intent");
        return null;
    }
}
