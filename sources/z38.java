// default package

import android.app.Notification;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z38 extends a48 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final sn8 g;
    public String h;
    public Boolean i;

    public z38() {
        sn8 sn8Var = new sn8();
        sn8Var.a = "";
        sn8Var.b = null;
        sn8Var.c = null;
        sn8Var.d = null;
        sn8Var.e = false;
        sn8Var.f = false;
        this.g = sn8Var;
    }

    @Override // a48
    public final void a(Bundle bundle) {
        super.a(bundle);
        sn8 sn8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", sn8Var.a);
        bundle.putBundle("android.messagingStyleUser", sn8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", y38.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", y38.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // a48
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(k61 k61Var) {
        boolean booleanValue;
        y38 y38Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) k61Var.c;
        r38 r38Var = this.a;
        int i = 0;
        if (r38Var == null || r38Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
            Boolean bool = this.i;
            if (bool != null) {
                booleanValue = bool.booleanValue();
            }
            booleanValue = false;
        } else {
            if (this.h != null) {
                booleanValue = true;
            }
            booleanValue = false;
        }
        this.i = Boolean.valueOf(booleanValue);
        int i2 = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.e;
        if (i2 >= 24) {
            sn8 sn8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? v38.a(fq.G(sn8Var)) : t38.b(sn8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                t38.a(a, ((y38) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    u38.a(a, ((y38) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                t38.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                v38.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                y38Var = (y38) arrayList.get(size4);
                if (!TextUtils.isEmpty(y38Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                y38Var = !arrayList.isEmpty() ? (y38) w50.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (y38Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(y38Var.c.a);
        }
        if (y38Var != null) {
            builder.setContentText(this.h != null ? d(y38Var) : y38Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((y38) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                y38 y38Var2 = (y38) arrayList.get(size);
                CharSequence d = z ? d(y38Var2) : y38Var2.a;
                if (size != arrayList.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) "\n");
                }
                spannableStringBuilder.insert(0, d);
            }
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(spannableStringBuilder);
        }
        z = true;
        while (size >= 0) {
        }
        new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(spannableStringBuilder);
    }

    @Override // a48
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(y38 y38Var) {
        String str = lk0.b;
        lk0 lk0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? lk0.e : lk0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = y38Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = lk0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = y38Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) lk0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public z38(sn8 sn8Var) {
        if (!TextUtils.isEmpty(sn8Var.a)) {
            this.g = sn8Var;
        } else {
            po6.j("User's name must not be empty.");
            throw null;
        }
    }
}
