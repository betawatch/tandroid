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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ys7 extends zs7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ac8 g;
    public String h;
    public Boolean i;

    public ys7() {
        ac8 ac8Var = new ac8();
        ac8Var.a = "";
        ac8Var.b = null;
        ac8Var.c = null;
        ac8Var.d = null;
        ac8Var.e = false;
        ac8Var.f = false;
        this.g = ac8Var;
    }

    @Override // zs7
    public final void a(Bundle bundle) {
        super.a(bundle);
        ac8 ac8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", ac8Var.a);
        bundle.putBundle("android.messagingStyleUser", ac8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", xs7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", xs7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // zs7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(o41 o41Var) {
        boolean booleanValue;
        xs7 xs7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) o41Var.c;
        qs7 qs7Var = this.a;
        int i = 0;
        if (qs7Var == null || qs7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            ac8 ac8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? us7.a(so.G(ac8Var)) : ss7.b(ac8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                ss7.a(a, ((xs7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ts7.a(a, ((xs7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                ss7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                us7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                xs7Var = (xs7) arrayList.get(size4);
                if (!TextUtils.isEmpty(xs7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                xs7Var = !arrayList.isEmpty() ? (xs7) z00.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (xs7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(xs7Var.c.a);
        }
        if (xs7Var != null) {
            builder.setContentText(this.h != null ? d(xs7Var) : xs7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((xs7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                xs7 xs7Var2 = (xs7) arrayList.get(size);
                CharSequence d = z ? d(xs7Var2) : xs7Var2.a;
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

    @Override // zs7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(xs7 xs7Var) {
        String str = qi0.b;
        qi0 qi0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? qi0.e : qi0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = xs7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = qi0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = xs7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qi0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public ys7(ac8 ac8Var) {
        if (!TextUtils.isEmpty(ac8Var.a)) {
            this.g = ac8Var;
        } else {
            nf6.i("User's name must not be empty.");
            throw null;
        }
    }
}
