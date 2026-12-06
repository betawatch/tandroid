// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.time.LocalDate;
import j$.time.Period;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vy8 extends be9 {
    public final hy8 c;
    public final Context d;
    public final HashMap e = new HashMap();
    public final /* synthetic */ ProfileActivity f;

    public vy8(ProfileActivity profileActivity, Context context) {
        this.f = profileActivity;
        this.c = profileActivity.O5;
        this.d = context;
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        int b = ef9Var.b();
        ProfileActivity profileActivity = this.f;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        ProfileActivity profileActivity = this.f;
        if (profileActivity.g3 != -1) {
            int b = ef9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.o4) {
                return false;
            }
        } else {
            View view = ef9Var.a;
            if (view instanceof ric) {
                Object currentObject = ((ric) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && ijc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = ef9Var.f;
            if (i == 1 || i == 5 || i == 7 || i == 11 || i == 31 || i == 28 || i == 12 || i == 13 || i == 9 || i == 10 || i == 25 || i == 32) {
                return false;
            }
        }
        return true;
    }

    public final CharSequence E(String str, ArrayList arrayList, String str2) {
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int i = 0;
            while (i < arrayList2.size()) {
                if (!((TLRPC.TL_username) arrayList2.get(i)).active || (str != null && str.equals(((TLRPC.TL_username) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(f10.i("@", tL_username.username));
                    HashMap hashMap = this.e;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        ny8 ny8Var = new ny8(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, ny8Var);
                        clickableSpan = ny8Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new lr4(svb.Xc, this.c), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = fg6.M0(2131743265, null);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf("%1$s");
                if (indexOf >= 0) {
                    spannableStringBuilder2.replace(indexOf, indexOf + 4, (CharSequence) spannableStringBuilder);
                }
                return spannableStringBuilder2;
            }
        }
        return str2;
    }

    public final int F(int i) {
        return svb.w0(i, this.f.O5);
    }

    @Override // ie9
    public final int b() {
        return this.f.O2;
    }

    @Override // ie9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.f;
        if (i == profileActivity.E3 || i == profileActivity.w4 || i == profileActivity.f3 || i == profileActivity.T2 || i == profileActivity.q3 || i == profileActivity.v3 || i == profileActivity.q4) {
            return 1;
        }
        if (i == profileActivity.H3 || i == profileActivity.J3 || i == profileActivity.U2 || i == profileActivity.V2) {
            return 2;
        }
        if (i == profileActivity.M3 || i == profileActivity.W2) {
            return 19;
        }
        if (i == profileActivity.I3) {
            return 30;
        }
        if (i == profileActivity.K3 || i == profileActivity.L3 || i == profileActivity.X2) {
            return 3;
        }
        if (i == profileActivity.t4 || i == profileActivity.u4 || i == profileActivity.W3 || i == profileActivity.Y3 || i == profileActivity.X3 || i == profileActivity.A4 || i == profileActivity.B4 || i == profileActivity.C4 || i == profileActivity.D4 || i == profileActivity.J4 || i == profileActivity.z4 || i == profileActivity.P4 || i == profileActivity.O4 || i == profileActivity.V3 || i == profileActivity.g3 || i == profileActivity.i3 || i == profileActivity.h3 || i == profileActivity.j3 || i == profileActivity.k3 || i == profileActivity.r3 || i == profileActivity.o3 || i == profileActivity.l3 || i == profileActivity.n3 || i == profileActivity.s3 || i == profileActivity.t3 || i == profileActivity.w3 || i == profileActivity.x3 || i == profileActivity.y3 || i == profileActivity.z3 || i == profileActivity.P2 || i == profileActivity.d4 || i == profileActivity.b4 || i == profileActivity.a4 || i == profileActivity.m3 || i == profileActivity.j4 || i == profileActivity.i4 || i == profileActivity.E4 || i == profileActivity.F4 || i == profileActivity.G4) {
            return 4;
        }
        i2 = profileActivity.botPermissionLocation;
        if (i == i2) {
            return 4;
        }
        i3 = profileActivity.botPermissionBiometry;
        if (i == i3) {
            return 4;
        }
        i4 = profileActivity.botPermissionEmojiStatus;
        if (i == i4 || i == profileActivity.h4) {
            return 4;
        }
        if (i == profileActivity.N3) {
            return 5;
        }
        if (i == profileActivity.O3) {
            return 6;
        }
        if (i == profileActivity.R3) {
            return 20;
        }
        if (i == profileActivity.Q4 || i == profileActivity.K4 || i == profileActivity.p4 || i == profileActivity.v4 || i == profileActivity.e3 || i == profileActivity.p3 || i == profileActivity.u3 || i == profileActivity.Q2 || i == profileActivity.c3 || i == profileActivity.Y2 || i == profileActivity.k4 || i == profileActivity.Z3 || i == profileActivity.c4 || i == profileActivity.S2 || i == profileActivity.a3 || i == profileActivity.I4 || i == profileActivity.s4 || i == profileActivity.H4 || i == profileActivity.n4) {
            return 7;
        }
        if (i >= profileActivity.x4 && i < profileActivity.y4) {
            return 8;
        }
        if (i == profileActivity.B3) {
            return 11;
        }
        if (i == profileActivity.C3) {
            return 31;
        }
        if (i == profileActivity.D3) {
            return 12;
        }
        if (i == profileActivity.N4) {
            return 13;
        }
        if (i == profileActivity.A3) {
            return 14;
        }
        if (i == profileActivity.d3 || i == profileActivity.b3 || i == profileActivity.Z2) {
            return 15;
        }
        if (i == profileActivity.e4) {
            return 17;
        }
        if (i == profileActivity.f4) {
            return 18;
        }
        if (i == profileActivity.g4) {
            return 24;
        }
        if (i == profileActivity.Q3) {
            return 21;
        }
        if (i == profileActivity.P3) {
            return 22;
        }
        if (i == profileActivity.R2) {
            return 23;
        }
        if (i == profileActivity.l4) {
            return 25;
        }
        if (i == profileActivity.S3 || i == profileActivity.U3) {
            return 26;
        }
        if (i == profileActivity.m4) {
            return 32;
        }
        if (i == profileActivity.o4) {
            return 33;
        }
        if (i == profileActivity.T3) {
            return 27;
        }
        return (i == profileActivity.F3 || i == profileActivity.G3) ? 28 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x101e  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x1022  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x10bf  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x10d3  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x10ff  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x1131  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x10c5  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        int i2;
        String L0;
        CharSequence charSequence;
        String str;
        int i3;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z2;
        String str6;
        boolean z3;
        boolean z4;
        boolean z5;
        TLRPC.TL_username tL_username;
        String str7;
        int i4;
        CharSequence h0;
        String L02;
        String str8;
        boolean z6;
        int i5;
        int i6;
        int i7;
        String str9;
        boolean z7;
        int i8;
        boolean z8;
        int i9;
        String str10;
        boolean z9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        int i14;
        int i15;
        int i16;
        boolean z11;
        int i17;
        boolean z12;
        String L03;
        String str11;
        boolean z13;
        TLRPC.ChatParticipant chatParticipant;
        String str12;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        TL_payments.starRefProgram starrefprogram;
        TL_payments.starRefProgram starrefprogram2;
        TL_bots.BotVerification botVerification;
        boolean z20;
        CharSequence charSequence2;
        Long l;
        TLRPC.User X1;
        TL_payments.starRefProgram starrefprogram3;
        TLRPC.User X12;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.f;
        ArrayList arrayList = profileActivity.V4;
        HashSet hashSet = profileActivity.n5;
        hy8 hy8Var = profileActivity.O5;
        int i20 = ef9Var.f;
        View view = ef9Var.a;
        hy8 hy8Var2 = this.c;
        String str13 = "";
        switch (i20) {
            case 1:
                vj5 vj5Var = (vj5) view;
                if (i == profileActivity.E3) {
                    if (!se2.T(profileActivity.F2) || profileActivity.F2.megagroup || profileActivity.L3 == -1) {
                        vj5Var.setText(fg6.L0(2131748944));
                    } else {
                        vj5Var.setText(fg6.L0(2131745901));
                    }
                } else if (i == profileActivity.w4) {
                    vj5Var.setText(fg6.L0(2131752342));
                } else if (i == profileActivity.f3) {
                    vj5Var.setText(fg6.L0(2131745656));
                } else if (i == profileActivity.T2) {
                    vj5Var.setText(fg6.L0(2131754705));
                } else if (i == profileActivity.q3) {
                    vj5Var.setText(fg6.L0(2131745152));
                } else if (i == profileActivity.v3) {
                    vj5Var.setText(fg6.L0(2131745159));
                } else if (i == profileActivity.q4) {
                    vj5Var.setText(fg6.L0(2131752982));
                }
                int F = F(svb.L6);
                RectF rectF = ProfileActivity.s7;
                vj5Var.setTextColor(F);
                break;
            case 2:
            case 19:
            case yt7.S /* 30 */:
                usb usbVar = (usb) view;
                if (i == profileActivity.V2) {
                    TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                    if (Y1 != null && Y1.birthday != null) {
                        boolean d = tk0.d(Y1);
                        TL_account.TL_birthday tL_birthday = Y1.birthday;
                        boolean z21 = (tL_birthday.flags & 1) != 0;
                        int years = z21 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String d0 = UserInfoActivity.d0(Y1.birthday);
                        usbVar.c(yx3.p(z21 ? fg6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", d0) : fg6.Z(d ? 2131746398 : 2131746395, d0), usbVar.a, new ta5((Object) this, (Object) ef9Var, i, (byte) 28)), fg6.L0(d ? 2131746399 : 2131746401), (!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) ? false : true);
                        if (!profileActivity.s1 && d && !profileActivity.getMessagesController().O3()) {
                            z6 = true;
                            z5 = z6;
                            z4 = false;
                        }
                    }
                    z6 = false;
                    z5 = z6;
                    z4 = false;
                } else {
                    if (i == profileActivity.H3) {
                        TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        if (X13 != null) {
                            if (!TextUtils.isEmpty(profileActivity.i5)) {
                                L02 = pvb.k(new StringBuilder("+"), profileActivity.i5, ud8.g());
                                str8 = profileActivity.i5;
                            } else if (!TextUtils.isEmpty(X13.phone)) {
                                String k = pvb.k(new StringBuilder("+"), X13.phone, ud8.g());
                                str8 = X13.phone;
                                L02 = k;
                            }
                            boolean z22 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.g5 = z22;
                            z = false;
                            usbVar.c(L02, fg6.L0(!z22 ? 2131754236 : 2131746966), false);
                        }
                        L02 = fg6.L0(2131746969);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.g5 = z22;
                        z = false;
                        usbVar.c(L02, fg6.L0(!z22 ? 2131754236 : 2131746966), false);
                    } else {
                        if (i == profileActivity.I3) {
                            TLRPC.UserFull Y12 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                            if (Y12 != null) {
                                TLRPC.TL_textWithEntities tL_textWithEntities = Y12.note;
                                i4 = ((e) profileActivity).currentAccount;
                                if (uic.h(i4).p()) {
                                    h0 = k97.h0(tL_textWithEntities, false);
                                    if (!(h0 instanceof SpannableStringBuilder)) {
                                        h0 = new SpannableStringBuilder(h0);
                                    }
                                    ul.c((SpannableStringBuilder) h0, 1, false, false);
                                } else {
                                    h0 = k97.h0(k97.y5(tL_textWithEntities), false);
                                }
                                usbVar.d(h0, fg6.L0(2131746325), fg6.L0(2131746324));
                            }
                        } else if (i == profileActivity.M3) {
                            ArrayList arrayList2 = new ArrayList();
                            if (profileActivity.e1 != 0) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                                if (X14 != null) {
                                    arrayList2.addAll(X14.usernames);
                                    if (!TextUtils.isEmpty(X14.username)) {
                                        tL_username = ai3.b(X14.username, arrayList2);
                                        str5 = X14.username;
                                        ArrayList arrayList3 = X14 != null ? new ArrayList() : new ArrayList(X14.usernames);
                                        if (TextUtils.isEmpty(str5)) {
                                            int i21 = 0;
                                            while (true) {
                                                if (i21 < arrayList3.size()) {
                                                    TLRPC.TL_username tL_username2 = (TLRPC.TL_username) arrayList3.get(i21);
                                                    if (tL_username2 == null || !tL_username2.active || TextUtils.isEmpty(tL_username2.username)) {
                                                        i21++;
                                                    } else {
                                                        str5 = tL_username2.username;
                                                        tL_username = tL_username2;
                                                    }
                                                }
                                            }
                                        }
                                        String L04 = fg6.L0(2131743271);
                                        if (str5 == null) {
                                            String concat = "@".concat(str5);
                                            if (tL_username == null || tL_username.editable) {
                                                str7 = concat;
                                            } else {
                                                SpannableString spannableString = new SpannableString(concat);
                                                HashMap hashMap = this.e;
                                                ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                                if (clickableSpan == null) {
                                                    ny8 ny8Var = new ny8(this, tL_username, tL_username.username);
                                                    hashMap.put(tL_username, ny8Var);
                                                    clickableSpan = ny8Var;
                                                }
                                                spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                                                str7 = spannableString;
                                            }
                                        } else {
                                            str7 = "—";
                                        }
                                        ArrayList arrayList4 = arrayList3;
                                        str3 = str7;
                                        arrayList2 = arrayList4;
                                        z2 = !profileActivity.s1;
                                        str4 = L04;
                                    }
                                }
                                tL_username = null;
                                str5 = null;
                                if (X14 != null) {
                                }
                                if (TextUtils.isEmpty(str5)) {
                                }
                                String L042 = fg6.L0(2131743271);
                                if (str5 == null) {
                                }
                                ArrayList arrayList42 = arrayList3;
                                str3 = str7;
                                arrayList2 = arrayList42;
                                z2 = !profileActivity.s1;
                                str4 = L042;
                            } else if (profileActivity.F2 != null) {
                                TLRPC.Chat M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1));
                                str5 = se2.K(M0, false);
                                if (M0 != null) {
                                    arrayList2.addAll(M0.usernames);
                                }
                                if (se2.t0(M0)) {
                                    z3 = !profileActivity.s1;
                                    StringBuilder sb = new StringBuilder();
                                    er8.z(profileActivity.getMessagesController().P2, "/", str5, sb);
                                    String str14 = str13;
                                    if (profileActivity.g1 != 0) {
                                        str14 = "/" + profileActivity.g1;
                                    }
                                    sb.append(str14);
                                    str6 = sb.toString();
                                    str4 = fg6.L0(2131748896);
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(profileActivity.getMessagesController().P2);
                                    sb2.append("/c/");
                                    sb2.append(profileActivity.f1);
                                    String str15 = str13;
                                    if (profileActivity.g1 != 0) {
                                        str15 = "/" + profileActivity.g1;
                                    }
                                    sb2.append(str15);
                                    String sb3 = sb2.toString();
                                    str4 = fg6.L0(2131748892);
                                    str6 = sb3;
                                    z3 = false;
                                }
                                z2 = z3;
                                str3 = str6;
                            } else {
                                arrayList2 = new ArrayList();
                                str3 = "";
                                str4 = str3;
                                str5 = null;
                                z2 = false;
                            }
                            usbVar.c(str3, E(str5, arrayList2, str4), profileActivity.G3 == -1 && !(!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) && profileActivity.V2 < 0);
                            z4 = z2;
                            z5 = false;
                        } else if (i == profileActivity.J3) {
                            TLRPC.ChatFull chatFull = profileActivity.v2;
                            if (chatFull != null) {
                                TLRPC.ChannelLocation channelLocation = chatFull.location;
                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                    z = false;
                                    usbVar.c(((TLRPC.TL_channelLocation) channelLocation).address, fg6.L0(2131753946), false);
                                }
                            }
                        } else if (i == profileActivity.U2) {
                            i3 = ((e) profileActivity).currentAccount;
                            TLRPC.User f = uic.h(i3).f();
                            usbVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? fg6.L0(2131747507) : pvb.k(new StringBuilder("+"), f.phone, ud8.g()), fg6.L0(2131743855), true);
                            z = false;
                            usbVar.setContentDescriptionValueFirst(false);
                        } else {
                            z = false;
                            if (i == profileActivity.W2) {
                                i2 = ((e) profileActivity).currentAccount;
                                TLRPC.User f2 = uic.h(i2).f();
                                String L05 = fg6.L0(2131743271);
                                if (f2 == null || f2.usernames.size() <= 0) {
                                    String p = ijc.p(f2);
                                    if (f2 == null || TextUtils.isEmpty(p)) {
                                        L0 = fg6.L0(2131743258);
                                        charSequence = L05;
                                    } else {
                                        L0 = f10.i("@", p);
                                        charSequence = L05;
                                    }
                                } else {
                                    int i22 = 0;
                                    while (true) {
                                        if (i22 < f2.usernames.size()) {
                                            TLRPC.TL_username tL_username3 = f2.usernames.get(i22);
                                            if (tL_username3 == null || !tL_username3.active || TextUtils.isEmpty(tL_username3.username)) {
                                                i22++;
                                            } else {
                                                str = tL_username3.username;
                                            }
                                        } else {
                                            str = null;
                                        }
                                    }
                                    if (str == null) {
                                        str = f2.username;
                                    }
                                    L0 = (str == null || TextUtils.isEmpty(str)) ? fg6.L0(2131743258) : "@".concat(str);
                                    charSequence = E(str, f2.usernames, L05);
                                }
                                usbVar.c(L0, charSequence, true);
                                usbVar.setContentDescriptionValueFirst(true);
                            }
                        }
                        z = false;
                    }
                    z5 = z;
                    z4 = z5;
                }
                if (z5) {
                    Drawable drawable = usbVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int i23 = profileActivity.i2(svb.V6);
                    RectF rectF2 = ProfileActivity.s7;
                    drawable.setColorFilter(new PorterDuffColorFilter(i23, PorterDuff.Mode.MULTIPLY));
                    profileActivity.n7 = drawable;
                    if (ijc.c(profileActivity.w2)) {
                        usbVar.setImage(null);
                        usbVar.setImageClickListener(null);
                    } else {
                        usbVar.b(drawable, fg6.L0(2131749462));
                        usbVar.setImageClickListener(new dw8(profileActivity, (byte) 12));
                    }
                } else if (z4) {
                    Drawable drawable2 = usbVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int i24 = profileActivity.i2(svb.v8);
                    RectF rectF3 = ProfileActivity.s7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(i24, PorterDuff.Mode.MULTIPLY));
                    profileActivity.o7 = drawable2;
                    usbVar.b(drawable2, fg6.L0(2131750426));
                    usbVar.setImageClickListener(new dw8(profileActivity, (byte) 12));
                } else {
                    usbVar.setImage(null);
                    usbVar.setImageClickListener(null);
                }
                usbVar.setTag(Integer.valueOf(i));
                usbVar.a.setLoading(profileActivity.o5);
                usbVar.b.setLoading(profileActivity.o5);
                break;
            case 3:
                t1 t1Var = (t1) view;
                if (i == profileActivity.K3) {
                    TLRPC.User user = profileActivity.w2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.w2.id));
                    }
                    t1Var.f(profileActivity.w2.about, fg6.L0(2131743362), profileActivity.s2 || !(user == null || !user.premium || profileActivity.w2.about == null));
                    break;
                } else if (i == profileActivity.L3) {
                    String str16 = profileActivity.v2.about;
                    while (str16.contains("\n\n\n")) {
                        str16 = str16.replace("\n\n\n", "\n\n");
                    }
                    t1Var.f(str16, fg6.L0(2131751417), se2.T(profileActivity.F2) && !profileActivity.F2.megagroup);
                    break;
                } else if (i == profileActivity.X2) {
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.w2;
                        t1Var.f(userFull2 == null ? fg6.L0(2131748523) : userFull2.about, fg6.L0(2131743362), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.w2;
                        profileActivity.A2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        t1Var.f(fg6.L0(2131743362), fg6.L0(2131743361), false);
                        profileActivity.A2 = null;
                    }
                    t1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                ksb ksbVar = (ksb) view;
                int i25 = svb.m6;
                int i26 = svb.G6;
                ksbVar.g(i25, i26);
                ksbVar.setTag(Integer.valueOf(i26));
                if (i == profileActivity.t4) {
                    int i27 = profileActivity.getMessagesController().a1(Integer.valueOf(ai3.h(profileActivity.i1))).ttl;
                    ksbVar.q(fg6.L0(2131748331), i27 == 0 ? fg6.L0(2131745034) : fg6.c0(i27), false, false);
                } else if (i == profileActivity.O4) {
                    ksbVar.k(fg6.L0(2131743508), false);
                    ksbVar.g(-1, svb.p7);
                } else if (i == profileActivity.u4) {
                    kq5 kq5Var = new kq5();
                    TLRPC.EncryptedChat a1 = profileActivity.getMessagesController().a1(Integer.valueOf(ai3.h(profileActivity.i1)));
                    byte[] bArr = a1.key_hash;
                    kq5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = a1.auth_key;
                        Typeface typeface = ul.a;
                        byte[] bArr3 = new byte[16];
                        z11 = false;
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        kq5Var.a = bArr3;
                        a1.key_hash = bArr3;
                    } else {
                        z11 = false;
                    }
                    kq5Var.invalidateSelf();
                    ksbVar.v(fg6.L0(2131751090), kq5Var, z11);
                } else if (i == profileActivity.P4) {
                    ksbVar.g(-1, svb.o6);
                    if (profileActivity.F2.megagroup) {
                        ksbVar.k(fg6.L0(2131746336), false);
                    } else {
                        ksbVar.k(fg6.L0(2131746337), false);
                    }
                } else if (i == profileActivity.A4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.v2;
                    TLRPC.Chat chat = profileActivity.F2;
                    if (chatFull2 != null) {
                        if (!se2.T(chat) || profileActivity.F2.megagroup) {
                            ksbVar.s(fg6.L0(2131752342), fg6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        } else {
                            ksbVar.s(fg6.L0(2131752248), fg6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        }
                    } else if (!se2.T(chat) || profileActivity.F2.megagroup) {
                        ksbVar.o(R.drawable.msg_groups, fg6.L0(2131752342), i != profileActivity.K4 + (-1));
                    } else {
                        ksbVar.o(R.drawable.msg_groups, fg6.L0(2131752248), i != profileActivity.K4 + (-1));
                    }
                } else if (i == profileActivity.B4) {
                    if (profileActivity.v2 != null) {
                        ksbVar.s(fg6.L0(2131744031), String.format("%d", Integer.valueOf(profileActivity.v2.requests_pending)), R.drawable.msg_requests, i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.C4) {
                    if (profileActivity.v2 != null) {
                        ksbVar.s(fg6.L0(2131752485), String.format("%d", Integer.valueOf(profileActivity.v2.admins_count)), R.drawable.msg_admins, i != profileActivity.K4 - 1);
                    } else {
                        ksbVar.o(R.drawable.msg_admins, fg6.L0(2131752485), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.D4) {
                    ksbVar.o(R.drawable.msg_customize, fg6.L0(2131752487), i != profileActivity.K4 - 1);
                } else if (i == profileActivity.G4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = ou0.g(i15).c(-profileActivity.f1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i28 = ou0.g(i16).i(-profileActivity.f1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i28 > 0) {
                        double d2 = i28 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) ul.p0((int) d2, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d2));
                        }
                    }
                    if (c.amount > 0) {
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) c7b.I0(c, 0.777f, ' '));
                    }
                    ksbVar.s(fg6.L0(2131752249), pk1.L(c7b.b1(false, spannableStringBuilder, 0.7f, null), ksbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.E4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = ou0.g(i14).c(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) c7b.I0(c2, 0.777f, ' '));
                    }
                    ksbVar.s(fg6.L0(2131753097), pk1.L(c7b.b1(false, spannableStringBuilder2, 0.7f, null), ksbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.F4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i29 = ou0.g(i13).i(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i29 > 0) {
                        double d3 = i29 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            z10 = false;
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) ul.p0((int) d3, 0));
                        } else {
                            z10 = false;
                            DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols2.setDecimalSeparator('.');
                            DecimalFormat decimalFormat2 = new DecimalFormat("#.##", decimalFormatSymbols2);
                            decimalFormat2.setMinimumFractionDigits(2);
                            decimalFormat2.setMaximumFractionDigits(3);
                            decimalFormat2.setGroupingUsed(false);
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) decimalFormat2.format(d3));
                        }
                    } else {
                        z10 = false;
                    }
                    ksbVar.s(fg6.L0(2131753096), pk1.L(c7b.b1(z10, spannableStringBuilder3, 0.7f, null), ksbVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.J4) {
                    if (profileActivity.v2 != null) {
                        String L06 = fg6.L0(2131752420);
                        TLRPC.ChatFull chatFull3 = profileActivity.v2;
                        ksbVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.K4 - 1);
                    } else {
                        ksbVar.o(R.drawable.msg_user_remove, fg6.L0(2131752420), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.z4) {
                    ksbVar.g(i25, i26);
                    int i30 = i + 1;
                    ksbVar.o(R.drawable.msg_contact_add, fg6.L0(2131754394), profileActivity.K4 == -1 || (i30 >= profileActivity.x4 && i30 < profileActivity.y4));
                } else if (i == profileActivity.V3) {
                    ksbVar.k(fg6.L0(2131745272), true);
                } else if (i == profileActivity.a4) {
                    ksbVar.o(R.drawable.msg_contact_add, fg6.L0(2131754370), false);
                    ksbVar.g(i25, i26);
                } else if (i == profileActivity.X3) {
                    ksbVar.o(R.drawable.menu_reaction_delete_24, fg6.L0(2131751465), false);
                    ksbVar.g(svb.q7, svb.p7);
                } else if (i == profileActivity.Y3) {
                    TLRPC.Chat M02 = profileActivity.getMessagesController().M0(Long.valueOf(-profileActivity.f5));
                    if (M02 == null || !se2.w(2, M02)) {
                        ksbVar.o(R.drawable.msg_report, fg6.L0(2131745884), false);
                    } else {
                        ksbVar.o(R.drawable.msg_block2, fg6.L0(2131745883), false);
                    }
                    ksbVar.g(svb.q7, svb.p7);
                } else if (i == profileActivity.W3) {
                    ksbVar.k(fg6.L0(2131745859), false);
                    int i31 = svb.p7;
                    ksbVar.g(-1, i31);
                    ksbVar.g(-1, i31);
                } else if (i == profileActivity.h3) {
                    ksbVar.u(fg6.L0(2131748801), fg6.j0(), false, R.drawable.msg2_language, false);
                    ksbVar.setImageLeft(23);
                } else if (i == profileActivity.g3) {
                    ksbVar.o(R.drawable.msg2_notifications, fg6.L0(2131747597), true);
                } else if (i == profileActivity.i3) {
                    ksbVar.o(R.drawable.msg2_secret, fg6.L0(2131746448), true);
                } else if (i == profileActivity.j3) {
                    ksbVar.o(R.drawable.msg2_data, fg6.L0(2131751635), true);
                } else if (i == profileActivity.k3) {
                    ksbVar.o(R.drawable.msg2_discussion, fg6.L0(2131752168), true);
                } else if (i == profileActivity.l3) {
                    ksbVar.o(R.drawable.msg2_folder, fg6.L0(2131750649), true);
                } else if (i == profileActivity.n3) {
                    ksbVar.o(R.drawable.msg2_sticker, fg6.L0(2131744456), true);
                } else if (i == profileActivity.m3) {
                    ksbVar.o(R.drawable.msg2_battery, fg6.L0(2131746743), true);
                } else if (i == profileActivity.r3) {
                    ksbVar.o(R.drawable.msg2_ask_question, fg6.L0(2131753971), true);
                } else if (i == profileActivity.s3) {
                    ksbVar.o(R.drawable.msg2_help, fg6.L0(2131743837), true);
                } else if (i == profileActivity.t3) {
                    ksbVar.o(R.drawable.msg2_policy, fg6.L0(2131746460), false);
                } else if (i == profileActivity.w3) {
                    ksbVar.k(fg6.L0(2131751571), true);
                } else if (i == profileActivity.x3) {
                    ksbVar.k(fg6.L0(2131751572), true);
                } else if (i == profileActivity.y3) {
                    ksbVar.k(fg6.L0(2131751608), profileActivity.z3 != -1);
                } else if (i == profileActivity.z3) {
                    ksbVar.k("Switch Backend", false);
                } else if (i == profileActivity.o3) {
                    ksbVar.o(R.drawable.msg2_devices, fg6.L0(2131751413), true);
                } else if (i == profileActivity.P2) {
                    profileActivity.W.L(86);
                    profileActivity.W.H();
                    ksbVar.p(fg6.L0(2131745189), profileActivity.W, false);
                    ksbVar.g(svb.v6, svb.u6);
                    ksbVar.getImageView().setPadding(0, 0, 0, ul.M(8.0f));
                    ksbVar.setImageLeft(12);
                    profileActivity.N2 = ksbVar;
                } else if (i == profileActivity.b4) {
                    ksbVar.o(R.drawable.msg_contact_add, fg6.L0(2131753037), false);
                    ksbVar.g(svb.v6, svb.u6);
                } else if (i == profileActivity.d4) {
                    ksbVar.o(R.drawable.msg_groups_create, fg6.L0(2131754365), false);
                } else if (i == profileActivity.f4) {
                    ksbVar.p(fg6.L0(2131743826), new im(ul.M(24.0f), ul.M(24.0f), xr8.d().f), true);
                    ksbVar.setImageLeft(23);
                } else if (i == profileActivity.g4) {
                    i12 = ((e) profileActivity).currentAccount;
                    x4b t = x4b.t(i12);
                    long j = t.m().amount;
                    String L07 = fg6.L0(2131748348);
                    CharSequence charSequence3 = str13;
                    if (t.e) {
                        charSequence3 = str13;
                        if (j > 0) {
                            charSequence3 = c7b.H0(t.m(), 0.85f, ' ');
                        }
                    }
                    ksbVar.t(L07, charSequence3, new im(ul.M(24.0f), ul.M(24.0f), xr8.d().h), true);
                    ksbVar.setImageLeft(23);
                } else if (i == profileActivity.h4) {
                    i11 = ((e) profileActivity).currentAccount;
                    x4b I = x4b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = fg6.L0(2131748044);
                    CharSequence charSequence4 = str13;
                    if (I.e) {
                        charSequence4 = str13;
                        if (j2 > 0) {
                            charSequence4 = c7b.H0(I.m(), 0.85f, ' ');
                        }
                    }
                    ksbVar.s(L08, charSequence4, R.drawable.settings_gram_24, true);
                    ksbVar.setImageLeft(23);
                } else if (i == profileActivity.i4) {
                    ksbVar.o(R.drawable.menu_shop, fg6.L0(2131743847), true);
                    ksbVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    ksbVar.o(R.drawable.menu_gift, fg6.L0(2131745312), false);
                    ksbVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = fg6.L0(2131752983);
                        wr0 wr0Var = profileActivity.t2;
                        if (wr0Var == null || !wr0Var.f()) {
                            str10 = L09;
                            z9 = false;
                        } else {
                            str10 = L09;
                            z9 = true;
                        }
                        int F2 = F(svb.jk);
                        i10 = profileActivity.botPermissionBiometry;
                        ksbVar.m(str10, z9, R.drawable.filled_access_location, F2, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = fg6.L0(2131752985);
                            xp0 xp0Var = profileActivity.u2;
                            ksbVar.m(L010, xp0Var != null && xp0Var.e, R.drawable.filled_access_fingerprint, F(svb.mk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = fg6.L0(2131752984);
                                TLRPC.UserFull userFull4 = profileActivity.w2;
                                if (userFull4 == null || !userFull4.bot_can_manage_emoji_status) {
                                    str9 = L011;
                                    z7 = false;
                                } else {
                                    str9 = L011;
                                    z7 = true;
                                }
                                int F3 = F(svb.hk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z8 = false;
                                        ksbVar.m(str9, z7, R.drawable.filled_access_sleeping, F3, z8);
                                    }
                                }
                                z8 = true;
                                ksbVar.m(str9, z7, R.drawable.filled_access_sleeping, F3, z8);
                            }
                        }
                    }
                }
                qwb.U(ksbVar.c, svb.I6, hy8Var2);
                break;
            case 6:
                jv7 jv7Var = (jv7) view;
                if (i == profileActivity.O3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences w1 = qh7.w1(i17);
                    long j3 = profileActivity.i1;
                    if (j3 == 0) {
                        j3 = profileActivity.e1;
                        if (j3 == 0) {
                            j3 = -profileActivity.f1;
                        }
                    }
                    String p2 = xv7.p(j3, profileActivity.g1, false);
                    boolean z23 = w1.getBoolean("custom_" + p2, false);
                    boolean contains = w1.contains("notify2_" + p2);
                    int g = ez6.g("notify2_", p2, w1, 0);
                    int g2 = ez6.g("notifyuntil_", p2, w1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z23 ? fg6.L0(2131747593) : fg6.L0(2131747567);
                            z13 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = fg6.Y(2131742365, "WillUnmuteIn", fg6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = fg6.Y(2131742365, "WillUnmuteIn", fg6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = fg6.Y(2131742365, "WillUnmuteIn", fg6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            } else {
                                z13 = false;
                                str11 = null;
                            }
                            z13 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z12 = profileActivity.getNotificationsController().w(j3);
                            if (z12) {
                                L03 = fg6.L0(2131747569);
                            } else if (z23) {
                                str11 = fg6.L0(2131747593);
                                z13 = z12;
                            } else {
                                L03 = fg6.L0(2131747567);
                            }
                            str11 = L03;
                            z13 = z12;
                        }
                        z12 = true;
                        if (z12) {
                        }
                        str11 = L03;
                        z13 = z12;
                    } else {
                        if (g != 1) {
                            z12 = false;
                            if (z12) {
                            }
                            str11 = L03;
                            z13 = z12;
                        }
                        z12 = true;
                        if (z12) {
                        }
                        str11 = L03;
                        z13 = z12;
                    }
                    if (str11 == null) {
                        str11 = fg6.L0(2131747569);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, fg6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    jv7Var.setAnimationsEnabled(profileActivity.r5);
                    jv7Var.b(fg6.L0(2131747599), str11, 0, z13, 0, false, profileActivity.l4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                ric ricVar = (ric) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.U4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.x4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.x4);
                } catch (Exception e) {
                    if4.f(e);
                    chatParticipant = null;
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = fg6.L0(2131752390);
                            }
                            z17 = true;
                            z18 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = fg6.L0(2131752488);
                            }
                            z19 = channelParticipant.promoted_by == profileActivity.getUserConfig().e();
                            z17 = true;
                            z18 = false;
                            z16 = z18;
                            z15 = z19;
                            str12 = str17;
                            z14 = z17;
                        } else {
                            z17 = false;
                            z18 = false;
                        }
                        z19 = false;
                        z16 = z18;
                        z15 = z19;
                        str12 = str17;
                        z14 = z17;
                    } else {
                        String str18 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = fg6.L0(2131752390);
                            }
                            str12 = str18;
                            z14 = true;
                            z15 = false;
                            z16 = true;
                        } else {
                            if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                                if (TextUtils.isEmpty(str18)) {
                                    str18 = fg6.L0(2131752488);
                                }
                                z15 = chatParticipant.inviter_id == profileActivity.getUserConfig().e();
                                str12 = str18;
                                z14 = true;
                            } else {
                                str12 = str18;
                                z14 = false;
                                z15 = false;
                            }
                            z16 = false;
                        }
                    }
                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                    ricVar.a(str12, z14, z16, ijc.D(X15) && se2.h(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1))), new ax5(this, X15, str12, z14, z16, z15, (byte) 1));
                    ricVar.e(X15, i != profileActivity.y4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                lja ljaVar = (lja) view;
                if (i == profileActivity.d3) {
                    ljaVar.setType(1);
                    break;
                } else if (i == profileActivity.b3) {
                    ljaVar.setType(0);
                    break;
                } else if (i == profileActivity.Z2) {
                    ljaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((atb) view).setText(fg6.L0(2131753140));
                break;
            case 20:
                ((osb) view).f(fg6.L0(2131747599), !profileActivity.getMessagesController().o2(profileActivity.a(), profileActivity.g1), false);
                break;
            case 21:
                r19 r19Var = (r19) view;
                TLRPC.UserFull userFull5 = profileActivity.w2;
                r19Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.N3 < 0 && !profileActivity.s1);
                break;
            case 22:
                m19 m19Var = (m19) view;
                m19Var.setOnTimezoneSwitchClick(new jy8(this, (byte) 1));
                TLRPC.UserFull userFull6 = profileActivity.w2;
                m19Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.R4, profileActivity.S4, (profileActivity.N3 < 0 && !profileActivity.s1) || profileActivity.Q3 >= 0);
                break;
            case 23:
                wz8 wz8Var = (wz8) view;
                TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.w2.personal_channel_id));
                vz8 vz8Var = profileActivity.x2;
                wz8Var.a(vz8Var != null ? vz8Var.d : null, M03);
                break;
            case 26:
                atb atbVar = (atb) view;
                atbVar.setLinkTextRippleColor(null);
                if (i == profileActivity.S3) {
                    profileActivity.getMessagesController().b2(profileActivity.a());
                    TLRPC.UserFull userFull7 = profileActivity.w2;
                    if (userFull7 != null) {
                        botVerification = userFull7.bot_verification;
                    } else {
                        TLRPC.ChatFull chatFull4 = profileActivity.v2;
                        botVerification = chatFull4 != null ? chatFull4.bot_verification : null;
                    }
                    if (userFull7 == null || !TLObject.hasFlag(userFull7.flags2, 33554432)) {
                        z20 = true;
                        charSequence2 = "\n\n";
                        l = null;
                    } else {
                        z20 = true;
                        charSequence2 = "\n\n";
                        l = Long.valueOf(profileActivity.w2.bot_manager_id);
                    }
                    TLRPC.UserFull userFull8 = profileActivity.w2;
                    TLRPC.PeerSettings peerSettings = userFull8 != null ? userFull8.settings : null;
                    TLRPC.User X16 = (peerSettings == null || peerSettings.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_inviter_id));
                    TLRPC.User X17 = (peerSettings == null || peerSettings.bot_owner_id == 0) ? null : profileActivity.getMessagesController().X1(Long.valueOf(peerSettings.bot_owner_id));
                    if (profileActivity.l4 >= 0 || botVerification != null || l != null || X16 != null || X17 != null) {
                        atbVar.setFixedSize(0);
                        TLRPC.User X18 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        boolean z24 = (X18 != null && X18.bot && X18.bot_can_edit) ? z20 : false;
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        if (profileActivity.l4 >= 0) {
                            spannableStringBuilder4.append(ul.R2(fg6.L0(z24 ? 2131746380 : 2131746382), new ga8((byte) 4, (Object) this, z24)));
                            if (botVerification != null || l != null) {
                                spannableStringBuilder4.append("\n\n\n");
                            }
                        }
                        if (botVerification != null) {
                            spannableStringBuilder4.append("x");
                            spannableStringBuilder4.setSpan(new um(botVerification.icon, atbVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            SpannableString spannableString2 = new SpannableString(k97.h0(botVerification.description, false));
                            try {
                                ul.c(spannableString2, z20 ? 1 : 0, false, false);
                                for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                    int spanStart = spannableString2.getSpanStart(uRLSpan);
                                    int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                    String url = uRLSpan.getURL();
                                    spannableString2.removeSpan(uRLSpan);
                                    spannableString2.setSpan(new my8(this, url, url), spanStart, spanEnd, 33);
                                }
                            } catch (Exception e2) {
                                if4.f(e2);
                            }
                            spannableStringBuilder4.append((CharSequence) spannableString2);
                        } else if (l != null && (X1 = profileActivity.getMessagesController().X1(l)) != null) {
                            int length = spannableStringBuilder4.length();
                            spannableStringBuilder4.append("</>");
                            spannableStringBuilder4.setSpan(new ro2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            spannableStringBuilder4.append(ul.O2(fg6.Z(2131746384, ijc.p(X1)), svb.Xc, hy8Var, new yo8(this, l, (byte) 27), false));
                        }
                        if (X16 != null || X17 != null) {
                            if (spannableStringBuilder4.length() > 0) {
                                spannableStringBuilder4.append(charSequence2);
                            }
                            if (X16 != null) {
                                final long j4 = X16.id;
                                final byte b = 0;
                                spannableStringBuilder4.append(ul.O2(fg6.Z(2131746387, ijc.r(X16)), svb.Xc, hy8Var, new Runnable(this) { // from class: ky8
                                    public final /* synthetic */ vy8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b2 = b;
                                        long j5 = j4;
                                        vy8 vy8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                vy8Var.f.presentFragment(ProfileActivity.a3(j5));
                                                break;
                                            default:
                                                vy8Var.f.presentFragment(ProfileActivity.a3(j5));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                            if (X17 != null) {
                                if (X16 != null) {
                                    spannableStringBuilder4.append("\n");
                                }
                                final long j5 = X17.id;
                                final byte b2 = 1;
                                spannableStringBuilder4.append(ul.O2(fg6.Z(2131746388, ijc.r(X17)), svb.Xc, hy8Var, new Runnable(this) { // from class: ky8
                                    public final /* synthetic */ vy8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b22 = b2;
                                        long j52 = j5;
                                        vy8 vy8Var = this.b;
                                        switch (b22) {
                                            case 0:
                                                vy8Var.f.presentFragment(ProfileActivity.a3(j52));
                                                break;
                                            default:
                                                vy8Var.f.presentFragment(ProfileActivity.a3(j52));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                        }
                        atbVar.setLinkTextRippleColor(Integer.valueOf(svb.r1(0.2f, F(svb.B6))));
                        atbVar.setText(spannableStringBuilder4);
                        break;
                    } else {
                        atbVar.setFixedSize(14);
                        atbVar.setText(null);
                        break;
                    }
                } else if (i == profileActivity.U3) {
                    TLRPC.User X19 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X19 == null || !X19.bot || !X19.bot_can_edit) {
                        atbVar.setFixedSize(0);
                        String r = ijc.r(X19);
                        TLRPC.UserFull userFull9 = profileActivity.w2;
                        atbVar.setText(fg6.Z(2131746390, r, ec.J0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                        break;
                    } else {
                        atbVar.setFixedSize(0);
                        String r2 = ijc.r(X19);
                        TLRPC.UserFull userFull10 = profileActivity.w2;
                        atbVar.setText(fg6.Z(2131746389, r2, ec.J0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                        break;
                    }
                }
                break;
            case 27:
                bc bcVar = (bc) view;
                bcVar.a(F(svb.jk), R.drawable.filled_affiliate, fg6.L0(2131746391), null);
                TLRPC.UserFull userFull11 = profileActivity.w2;
                bcVar.setPercent((userFull11 == null || (starrefprogram3 = userFull11.starref_program) == null) ? null : ec.J0(starrefprogram3.commission_permille));
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(ul.M(16.0f), ul.M(10.0f), ul.M(16.0f), ul.M(10.0f));
                if (i == profileActivity.m4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    ro2 ro2Var = new ro2(R.drawable.round_warn);
                    ro2Var.d(ul.M(1.0f));
                    ro2Var.y = svb.w0(svb.lk, hy8Var2);
                    profileActivity.q7 = ro2Var;
                    spannableStringBuilder5.setSpan(ro2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) fg6.Z(2131746296, ijc.l(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                vp2 vp2Var = (vp2) view;
                if (profileActivity.F2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    vp2Var.a(i19, profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.F2.linked_community_id)));
                    break;
                } else if (profileActivity.e1 != 0 && (X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    vp2Var.a(i18, profileActivity.getMessagesController().M0(Long.valueOf(X12.linked_community_id)));
                    break;
                }
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View qy8Var;
        View view;
        View ry8Var;
        View view2;
        ProfileActivity profileActivity = this.f;
        byte b = 0;
        Context context = this.d;
        hy8 hy8Var = this.c;
        switch (i) {
            case 1:
                view = new vj5(this.d, svb.L6, 18, 7, false, hy8Var);
                qy8Var = view;
                break;
            case 2:
            case 19:
            case yt7.S /* 30 */:
                oy8 oy8Var = new oy8(18, hy8Var, this.d, i == 30, i == 19);
                oy8Var.setContentDescriptionValueFirst(true);
                view = oy8Var;
                qy8Var = view;
                break;
            case 3:
                py8 py8Var = new py8(this, context, profileActivity, hy8Var);
                profileActivity.B6 = py8Var;
                view2 = py8Var;
                qy8Var = view2;
                break;
            case 4:
                view2 = new xa2(this, context, hy8Var);
                qy8Var = view2;
                break;
            case 5:
                View or3Var = new or3(context, hy8Var);
                or3Var.setPadding(ul.M(20.0f), ul.M(4.0f), 0, 0);
                qy8Var = or3Var;
                break;
            case 6:
                qy8Var = new qy8(context, 18, 70, false, hy8Var);
                break;
            case 7:
                qy8Var = new xja(context, (to9) null);
                break;
            case 8:
                view = new ric(profileActivity.z4 == -1 ? 9 : 6, 0, hy8Var, this.d, true, false);
                qy8Var = view;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                atb atbVar = new atb(10, hy8Var, context);
                atbVar.getTextView().setGravity(1);
                qwb.X(atbVar.getTextView(), svb.A6, hy8Var);
                atbVar.getTextView().setMovementMethod(null);
                atbVar.setText(ul.D0());
                atbVar.getTextView().setPadding(0, ul.M(14.0f), 0, ul.M(14.0f));
                qy8Var = atbVar;
                break;
            case 11:
            case 31:
                ry8Var = new ry8(context, ul.M(i == 31 ? 12.0f : 6.0f));
                ry8Var.setTag(-33024);
                qy8Var = ry8Var;
                break;
            case 12:
                ry8Var = new sy8(this, context);
                ry8Var.setBackground(new ColorDrawable(0));
                ry8Var.setTag(-33024);
                qy8Var = ry8Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view3 = profileActivity.O;
                view3.setTag(-33024);
                qy8Var = view3;
                break;
            case 15:
                view2 = new uy8(this, context, hy8Var);
                qy8Var = view2;
                break;
            case 17:
                qy8Var = new atb(context, hy8Var);
                break;
            case 18:
            case 24:
                qy8Var = new b29(context, i == 18 ? 0 : 1, hy8Var);
                break;
            case 20:
                qy8Var = new osb(18, hy8Var, context, false);
                break;
            case 21:
                qy8Var = new r19(context, hy8Var);
                break;
            case 22:
                qy8Var = new ty8(context, hy8Var);
                break;
            case 23:
                qy8Var = new ly8(profileActivity, hy8Var);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                g61 g61Var = new g61(hy8Var, context, true);
                g61Var.f();
                g61Var.i(fg6.M0(2131746383, null), false, true);
                g61Var.setOnClickListener(new jy8(this, b));
                frameLayout.addView(g61Var, n0f.d(-1, 48.0f, yt7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view2 = frameLayout;
                qy8Var = view2;
                break;
            case 26:
                qy8Var = new atb(context, hy8Var);
                break;
            case 27:
                qy8Var = new bc(context, hy8Var);
                break;
            case 28:
                View m82Var = new m82(context, (byte) 21);
                m82Var.setTag(-33024);
                qy8Var = m82Var;
                break;
            case 32:
                qy8Var = new iz8(profileActivity, context);
                break;
            case 33:
                qy8Var = new vp2(context, hy8Var);
                break;
        }
        if (i != 13) {
            qy8Var.setLayoutParams(new qe9(-1, -2));
        }
        return new md9(qy8Var);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof usb) {
            ((usb) view).a.setLoading(profileActivity.o5);
            ((usb) view).b.setLoading(profileActivity.o5);
        }
    }

    @Override // ie9
    public final void z(ef9 ef9Var) {
        View view = ef9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}
