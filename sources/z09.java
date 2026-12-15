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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z09 extends dg9 {
    public final l09 c;
    public final Context d;
    public final HashMap e = new HashMap();
    public final /* synthetic */ ProfileActivity f;

    public z09(ProfileActivity profileActivity, Context context) {
        this.f = profileActivity;
        this.c = profileActivity.O5;
        this.d = context;
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        int b = fh9Var.b();
        ProfileActivity profileActivity = this.f;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        ProfileActivity profileActivity = this.f;
        if (profileActivity.g3 != -1) {
            int b = fh9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.o4) {
                return false;
            }
        } else {
            View view = fh9Var.a;
            if (view instanceof clc) {
                Object currentObject = ((clc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && tlc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = fh9Var.f;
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
                    SpannableString spannableString = new SpannableString(o40.j("@", tL_username.username));
                    HashMap hashMap = this.e;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        r09 r09Var = new r09(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, r09Var);
                        clickableSpan = r09Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new fs4(eyb.Rc, this.c), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = ii6.M0(2131743226, null);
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
        return eyb.u0(i, this.f.O5);
    }

    @Override // jg9
    public final int b() {
        return this.f.O2;
    }

    @Override // jg9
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
    /* JADX WARN: Removed duplicated region for block: B:297:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x101f  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x1023  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x10c0  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x10d4  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x1100  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x1132  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x10c6  */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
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
        String str8;
        int i4;
        CharSequence h0;
        String L02;
        String str9;
        boolean z6;
        byte b;
        String Z;
        int i5;
        int i6;
        int i7;
        String str10;
        boolean z7;
        int i8;
        boolean z8;
        int i9;
        String str11;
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
        String str12;
        boolean z13;
        TLRPC.ChatParticipant chatParticipant;
        String str13;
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
        l09 l09Var = profileActivity.O5;
        int i20 = fh9Var.f;
        View view = fh9Var.a;
        l09 l09Var2 = this.c;
        String str14 = "";
        switch (i20) {
            case 1:
                wl5 wl5Var = (wl5) view;
                if (i == profileActivity.E3) {
                    if (!bf2.T(profileActivity.F2) || profileActivity.F2.megagroup || profileActivity.L3 == -1) {
                        wl5Var.setText(ii6.L0(2131748918));
                    } else {
                        wl5Var.setText(ii6.L0(2131745868));
                    }
                } else if (i == profileActivity.w4) {
                    wl5Var.setText(ii6.L0(2131752343));
                } else if (i == profileActivity.f3) {
                    wl5Var.setText(ii6.L0(2131745623));
                } else if (i == profileActivity.T2) {
                    wl5Var.setText(ii6.L0(2131754705));
                } else if (i == profileActivity.q3) {
                    wl5Var.setText(ii6.L0(2131745113));
                } else if (i == profileActivity.v3) {
                    wl5Var.setText(ii6.L0(2131745120));
                } else if (i == profileActivity.q4) {
                    wl5Var.setText(ii6.L0(2131752983));
                }
                int F = F(eyb.F6);
                RectF rectF = ProfileActivity.s7;
                wl5Var.setTextColor(F);
                break;
            case 2:
            case 19:
            case sv7.S /* 30 */:
                ivb ivbVar = (ivb) view;
                if (i == profileActivity.V2) {
                    TLRPC.UserFull Y1 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                    if (Y1 != null && Y1.birthday != null) {
                        boolean d = zk0.d(Y1);
                        TL_account.TL_birthday tL_birthday = Y1.birthday;
                        boolean z21 = (tL_birthday.flags & 1) != 0;
                        int years = z21 ? Period.between(LocalDate.of(tL_birthday.year, tL_birthday.month, tL_birthday.day), LocalDate.now()).getYears() : -1;
                        String e0 = UserInfoActivity.e0(Y1.birthday);
                        if (z21) {
                            b = 1;
                            Z = ii6.G(years, d ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", e0);
                        } else {
                            b = 1;
                            Z = ii6.Z(d ? 2131746365 : 2131746362, e0);
                        }
                        ivbVar.c(ry3.q(Z, ivbVar.a, new jy8(this, fh9Var, i, b)), ii6.L0(d ? 2131746366 : 2131746368), (!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) ? false : true);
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
                                L02 = l4c.k(new StringBuilder("+"), profileActivity.i5, wf8.g());
                                str9 = profileActivity.i5;
                            } else if (!TextUtils.isEmpty(X13.phone)) {
                                String k = l4c.k(new StringBuilder("+"), X13.phone, wf8.g());
                                str9 = X13.phone;
                                L02 = k;
                            }
                            boolean z22 = str9 == null && str9.matches("888\\d{8}");
                            profileActivity.g5 = z22;
                            int i21 = !z22 ? 2131754236 : 2131746933;
                            z = false;
                            ivbVar.c(L02, ii6.L0(i21), false);
                        }
                        L02 = ii6.L0(2131746936);
                        str9 = null;
                        if (str9 == null) {
                        }
                        profileActivity.g5 = z22;
                        if (!z22) {
                        }
                        z = false;
                        ivbVar.c(L02, ii6.L0(i21), false);
                    } else {
                        if (i == profileActivity.I3) {
                            TLRPC.UserFull Y12 = profileActivity.getMessagesController().Y1(profileActivity.e1);
                            if (Y12 != null) {
                                TLRPC.TL_textWithEntities tL_textWithEntities = Y12.note;
                                i4 = ((e) profileActivity).currentAccount;
                                if (glc.h(i4).p()) {
                                    h0 = bb7.h0(tL_textWithEntities, false);
                                    if (!(h0 instanceof SpannableStringBuilder)) {
                                        h0 = new SpannableStringBuilder(h0);
                                    }
                                    bm.c((SpannableStringBuilder) h0, 1, false, false);
                                } else {
                                    h0 = bb7.h0(bb7.B5(tL_textWithEntities), false);
                                }
                                ivbVar.d(h0, ii6.L0(2131746292), ii6.L0(2131746291));
                            }
                        } else if (i == profileActivity.M3) {
                            ArrayList arrayList2 = new ArrayList();
                            if (profileActivity.e1 != 0) {
                                TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                                if (X14 != null) {
                                    arrayList2.addAll(X14.usernames);
                                    if (!TextUtils.isEmpty(X14.username)) {
                                        tL_username = si3.b(X14.username, arrayList2);
                                        str7 = X14.username;
                                        ArrayList arrayList3 = X14 != null ? new ArrayList() : new ArrayList(X14.usernames);
                                        if (TextUtils.isEmpty(str7)) {
                                            int i22 = 0;
                                            while (true) {
                                                if (i22 < arrayList3.size()) {
                                                    TLRPC.TL_username tL_username2 = (TLRPC.TL_username) arrayList3.get(i22);
                                                    if (tL_username2 == null || !tL_username2.active || TextUtils.isEmpty(tL_username2.username)) {
                                                        i22++;
                                                    } else {
                                                        str7 = tL_username2.username;
                                                        tL_username = tL_username2;
                                                    }
                                                }
                                            }
                                        }
                                        String L04 = ii6.L0(2131743232);
                                        if (str7 == null) {
                                            String concat = "@".concat(str7);
                                            if (tL_username == null || tL_username.editable) {
                                                str8 = concat;
                                            } else {
                                                SpannableString spannableString = new SpannableString(concat);
                                                HashMap hashMap = this.e;
                                                ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                                                if (clickableSpan == null) {
                                                    r09 r09Var = new r09(this, tL_username, tL_username.username);
                                                    hashMap.put(tL_username, r09Var);
                                                    clickableSpan = r09Var;
                                                }
                                                spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                                                str8 = spannableString;
                                            }
                                        } else {
                                            str8 = "—";
                                        }
                                        ArrayList arrayList4 = arrayList3;
                                        str3 = str8;
                                        arrayList2 = arrayList4;
                                        z2 = !profileActivity.s1;
                                        str5 = str7;
                                        str4 = L04;
                                    }
                                }
                                tL_username = null;
                                str7 = null;
                                if (X14 != null) {
                                }
                                if (TextUtils.isEmpty(str7)) {
                                }
                                String L042 = ii6.L0(2131743232);
                                if (str7 == null) {
                                }
                                ArrayList arrayList42 = arrayList3;
                                str3 = str8;
                                arrayList2 = arrayList42;
                                z2 = !profileActivity.s1;
                                str5 = str7;
                                str4 = L042;
                            } else if (profileActivity.F2 != null) {
                                TLRPC.Chat M0 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1));
                                str5 = bf2.K(M0, false);
                                if (M0 != null) {
                                    arrayList2.addAll(M0.usernames);
                                }
                                if (bf2.t0(M0)) {
                                    z3 = !profileActivity.s1;
                                    StringBuilder sb = new StringBuilder();
                                    dt8.A(profileActivity.getMessagesController().P2, "/", str5, sb);
                                    String str15 = str14;
                                    if (profileActivity.g1 != 0) {
                                        str15 = "/" + profileActivity.g1;
                                    }
                                    sb.append(str15);
                                    str6 = sb.toString();
                                    str4 = ii6.L0(2131748870);
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(profileActivity.getMessagesController().P2);
                                    sb2.append("/c/");
                                    sb2.append(profileActivity.f1);
                                    String str16 = str14;
                                    if (profileActivity.g1 != 0) {
                                        str16 = "/" + profileActivity.g1;
                                    }
                                    sb2.append(str16);
                                    String sb3 = sb2.toString();
                                    str4 = ii6.L0(2131748866);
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
                            ivbVar.c(str3, E(str5, arrayList2, str4), profileActivity.G3 == -1 && !(!profileActivity.q1 && profileActivity.P3 == -1 && profileActivity.Q3 == -1) && profileActivity.V2 < 0);
                            z4 = z2;
                            z5 = false;
                        } else if (i == profileActivity.J3) {
                            TLRPC.ChatFull chatFull = profileActivity.v2;
                            if (chatFull != null) {
                                TLRPC.ChannelLocation channelLocation = chatFull.location;
                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                    z = false;
                                    ivbVar.c(((TLRPC.TL_channelLocation) channelLocation).address, ii6.L0(2131753946), false);
                                }
                            }
                        } else if (i == profileActivity.U2) {
                            i3 = ((e) profileActivity).currentAccount;
                            TLRPC.User f = glc.h(i3).f();
                            ivbVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? ii6.L0(2131747474) : l4c.k(new StringBuilder("+"), f.phone, wf8.g()), ii6.L0(2131743816), true);
                            z = false;
                            ivbVar.setContentDescriptionValueFirst(false);
                        } else {
                            z = false;
                            if (i == profileActivity.W2) {
                                i2 = ((e) profileActivity).currentAccount;
                                TLRPC.User f2 = glc.h(i2).f();
                                String L05 = ii6.L0(2131743232);
                                if (f2 == null || f2.usernames.size() <= 0) {
                                    String p = tlc.p(f2);
                                    if (f2 == null || TextUtils.isEmpty(p)) {
                                        L0 = ii6.L0(2131743219);
                                        charSequence = L05;
                                    } else {
                                        L0 = o40.j("@", p);
                                        charSequence = L05;
                                    }
                                } else {
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 < f2.usernames.size()) {
                                            TLRPC.TL_username tL_username3 = f2.usernames.get(i23);
                                            if (tL_username3 == null || !tL_username3.active || TextUtils.isEmpty(tL_username3.username)) {
                                                i23++;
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
                                    L0 = (str == null || TextUtils.isEmpty(str)) ? ii6.L0(2131743219) : "@".concat(str);
                                    charSequence = E(str, f2.usernames, L05);
                                }
                                ivbVar.c(L0, charSequence, true);
                                ivbVar.setContentDescriptionValueFirst(true);
                            }
                        }
                        z = false;
                    }
                    z5 = z;
                    z4 = z5;
                }
                if (z5) {
                    Drawable drawable = ivbVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int j2 = profileActivity.j2(eyb.P6);
                    RectF rectF2 = ProfileActivity.s7;
                    drawable.setColorFilter(new PorterDuffColorFilter(j2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.n7 = drawable;
                    if (tlc.c(profileActivity.w2)) {
                        ivbVar.setImage(null);
                        ivbVar.setImageClickListener(null);
                    } else {
                        ivbVar.b(drawable, ii6.L0(2131749436));
                        ivbVar.setImageClickListener(new dy8(profileActivity, (byte) 12));
                    }
                } else if (z4) {
                    Drawable drawable2 = ivbVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int j22 = profileActivity.j2(eyb.p8);
                    RectF rectF3 = ProfileActivity.s7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(j22, PorterDuff.Mode.MULTIPLY));
                    profileActivity.o7 = drawable2;
                    ivbVar.b(drawable2, ii6.L0(2131750423));
                    ivbVar.setImageClickListener(new dy8(profileActivity, (byte) 12));
                } else {
                    ivbVar.setImage(null);
                    ivbVar.setImageClickListener(null);
                }
                ivbVar.setTag(Integer.valueOf(i));
                ivbVar.a.setLoading(profileActivity.o5);
                ivbVar.b.setLoading(profileActivity.o5);
                break;
            case 3:
                t1 t1Var = (t1) view;
                if (i == profileActivity.K3) {
                    TLRPC.User user = profileActivity.w2.user;
                    if (user == null) {
                        user = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.w2.id));
                    }
                    t1Var.f(profileActivity.w2.about, ii6.L0(2131743323), profileActivity.s2 || !(user == null || !user.premium || profileActivity.w2.about == null));
                    break;
                } else if (i == profileActivity.L3) {
                    String str17 = profileActivity.v2.about;
                    while (str17.contains("\n\n\n")) {
                        str17 = str17.replace("\n\n\n", "\n\n");
                    }
                    t1Var.f(str17, ii6.L0(2131751418), bf2.T(profileActivity.F2) && !profileActivity.F2.megagroup);
                    break;
                } else if (i == profileActivity.X2) {
                    TLRPC.UserFull userFull = profileActivity.w2;
                    if (userFull == null || !TextUtils.isEmpty(userFull.about)) {
                        TLRPC.UserFull userFull2 = profileActivity.w2;
                        t1Var.f(userFull2 == null ? ii6.L0(2131748497) : userFull2.about, ii6.L0(2131743323), profileActivity.getUserConfig().p());
                        TLRPC.UserFull userFull3 = profileActivity.w2;
                        profileActivity.A2 = userFull3 != null ? userFull3.about : null;
                    } else {
                        t1Var.f(ii6.L0(2131743323), ii6.L0(2131743322), false);
                        profileActivity.A2 = null;
                    }
                    t1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                yub yubVar = (yub) view;
                int i24 = eyb.g6;
                int i25 = eyb.A6;
                yubVar.g(i24, i25);
                yubVar.setTag(Integer.valueOf(i25));
                if (i == profileActivity.t4) {
                    int i26 = profileActivity.getMessagesController().a1(Integer.valueOf(si3.h(profileActivity.i1))).ttl;
                    yubVar.q(ii6.L0(2131748305), i26 == 0 ? ii6.L0(2131744995) : ii6.c0(i26), false, false);
                } else if (i == profileActivity.O4) {
                    yubVar.k(ii6.L0(2131743469), false);
                    yubVar.g(-1, eyb.j7);
                } else if (i == profileActivity.u4) {
                    ls5 ls5Var = new ls5();
                    TLRPC.EncryptedChat a1 = profileActivity.getMessagesController().a1(Integer.valueOf(si3.h(profileActivity.i1)));
                    byte[] bArr = a1.key_hash;
                    ls5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = a1.auth_key;
                        Typeface typeface = bm.a;
                        byte[] bArr3 = new byte[16];
                        z11 = false;
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        ls5Var.a = bArr3;
                        a1.key_hash = bArr3;
                    } else {
                        z11 = false;
                    }
                    ls5Var.invalidateSelf();
                    yubVar.v(ii6.L0(2131751091), ls5Var, z11);
                    yubVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.P4) {
                    yubVar.g(-1, eyb.i6);
                    if (profileActivity.F2.megagroup) {
                        yubVar.k(ii6.L0(2131746303), false);
                    } else {
                        yubVar.k(ii6.L0(2131746304), false);
                    }
                } else if (i == profileActivity.A4) {
                    TLRPC.ChatFull chatFull2 = profileActivity.v2;
                    TLRPC.Chat chat = profileActivity.F2;
                    if (chatFull2 != null) {
                        if (!bf2.T(chat) || profileActivity.F2.megagroup) {
                            yubVar.s(ii6.L0(2131752343), ii6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        } else {
                            yubVar.s(ii6.L0(2131752249), ii6.E(profileActivity.v2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.K4 + (-1));
                        }
                    } else if (!bf2.T(chat) || profileActivity.F2.megagroup) {
                        yubVar.o(R.drawable.msg_groups, ii6.L0(2131752343), i != profileActivity.K4 + (-1));
                    } else {
                        yubVar.o(R.drawable.msg_groups, ii6.L0(2131752249), i != profileActivity.K4 + (-1));
                    }
                } else if (i == profileActivity.B4) {
                    if (profileActivity.v2 != null) {
                        yubVar.s(ii6.L0(2131743992), String.format("%d", Integer.valueOf(profileActivity.v2.requests_pending)), R.drawable.msg_requests, i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.C4) {
                    if (profileActivity.v2 != null) {
                        yubVar.s(ii6.L0(2131752486), String.format("%d", Integer.valueOf(profileActivity.v2.admins_count)), R.drawable.msg_admins, i != profileActivity.K4 - 1);
                    } else {
                        yubVar.o(R.drawable.msg_admins, ii6.L0(2131752486), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.D4) {
                    yubVar.o(R.drawable.msg_customize, ii6.L0(2131752488), i != profileActivity.K4 - 1);
                } else if (i == profileActivity.G4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = tu0.g(i15).c(-profileActivity.f1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i27 = tu0.g(i16).i(-profileActivity.f1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d2 = i27 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d2, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) k9b.J0(c, 0.777f, ' '));
                    }
                    yubVar.s(ii6.L0(2131752250), vk1.L(k9b.c1(false, spannableStringBuilder, 0.7f, null), yubVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.E4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c2 = tu0.g(i14).c(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c2.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) k9b.J0(c2, 0.777f, ' '));
                    }
                    yubVar.s(ii6.L0(2131753098), vk1.L(k9b.c1(false, spannableStringBuilder2, 0.7f, null), yubVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.F4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i28 = tu0.g(i13).i(profileActivity.e1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i28 > 0) {
                        double d3 = i28 / 1.0E9d;
                        if (d3 > 1000.0d) {
                            z10 = false;
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) bm.p0((int) d3, 0));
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
                    yubVar.s(ii6.L0(2131753097), vk1.L(k9b.c1(z10, spannableStringBuilder3, 0.7f, null), yubVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.J4) {
                    if (profileActivity.v2 != null) {
                        String L06 = ii6.L0(2131752421);
                        TLRPC.ChatFull chatFull3 = profileActivity.v2;
                        yubVar.s(L06, String.format("%d", Integer.valueOf(Math.max(chatFull3.banned_count, chatFull3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.K4 - 1);
                    } else {
                        yubVar.o(R.drawable.msg_user_remove, ii6.L0(2131752421), i != profileActivity.K4 - 1);
                    }
                } else if (i == profileActivity.z4) {
                    yubVar.g(i24, i25);
                    int i29 = i + 1;
                    yubVar.o(R.drawable.msg_contact_add, ii6.L0(2131754394), profileActivity.K4 == -1 || (i29 >= profileActivity.x4 && i29 < profileActivity.y4));
                } else if (i == profileActivity.V3) {
                    yubVar.k(ii6.L0(2131745233), true);
                } else if (i == profileActivity.a4) {
                    yubVar.o(R.drawable.msg_contact_add, ii6.L0(2131754370), false);
                    yubVar.g(i24, i25);
                } else if (i == profileActivity.X3) {
                    yubVar.o(R.drawable.menu_reaction_delete_24, ii6.L0(2131751466), false);
                    yubVar.g(eyb.k7, eyb.j7);
                } else if (i == profileActivity.Y3) {
                    TLRPC.Chat M02 = profileActivity.getMessagesController().M0(Long.valueOf(-profileActivity.f5));
                    if (M02 == null || !bf2.w(2, M02)) {
                        yubVar.o(R.drawable.msg_report, ii6.L0(2131745851), false);
                    } else {
                        yubVar.o(R.drawable.msg_block2, ii6.L0(2131745850), false);
                    }
                    yubVar.g(eyb.k7, eyb.j7);
                } else if (i == profileActivity.W3) {
                    yubVar.k(ii6.L0(2131745826), false);
                    int i30 = eyb.j7;
                    yubVar.g(-1, i30);
                    yubVar.g(-1, i30);
                } else if (i == profileActivity.h3) {
                    yubVar.u(ii6.L0(2131748775), ii6.j0(), false, R.drawable.msg2_language, false);
                    yubVar.setImageLeft(23);
                } else if (i == profileActivity.g3) {
                    yubVar.o(R.drawable.msg2_notifications, ii6.L0(2131747564), true);
                } else if (i == profileActivity.i3) {
                    yubVar.o(R.drawable.msg2_secret, ii6.L0(2131746415), true);
                } else if (i == profileActivity.j3) {
                    yubVar.o(R.drawable.msg2_data, ii6.L0(2131751636), true);
                } else if (i == profileActivity.k3) {
                    yubVar.o(R.drawable.msg2_discussion, ii6.L0(2131752169), true);
                } else if (i == profileActivity.l3) {
                    yubVar.o(R.drawable.msg2_folder, ii6.L0(2131750650), true);
                } else if (i == profileActivity.n3) {
                    yubVar.o(R.drawable.msg2_sticker, ii6.L0(2131744417), true);
                } else if (i == profileActivity.m3) {
                    yubVar.o(R.drawable.msg2_battery, ii6.L0(2131746710), true);
                } else if (i == profileActivity.r3) {
                    yubVar.o(R.drawable.msg2_ask_question, ii6.L0(2131753971), true);
                } else if (i == profileActivity.s3) {
                    yubVar.o(R.drawable.msg2_help, ii6.L0(2131743798), true);
                } else if (i == profileActivity.t3) {
                    yubVar.o(R.drawable.msg2_policy, ii6.L0(2131746427), false);
                } else if (i == profileActivity.w3) {
                    yubVar.k(ii6.L0(2131751572), true);
                } else if (i == profileActivity.x3) {
                    yubVar.k(ii6.L0(2131751573), true);
                } else if (i == profileActivity.y3) {
                    yubVar.k(ii6.L0(2131751609), profileActivity.z3 != -1);
                } else if (i == profileActivity.z3) {
                    yubVar.k("Switch Backend", false);
                } else if (i == profileActivity.o3) {
                    yubVar.o(R.drawable.msg2_devices, ii6.L0(2131751414), true);
                } else if (i == profileActivity.P2) {
                    profileActivity.W.L(86);
                    profileActivity.W.H();
                    yubVar.p(ii6.L0(2131745150), profileActivity.W, false);
                    yubVar.g(eyb.p6, eyb.o6);
                    yubVar.getImageView().setPadding(0, 0, 0, bm.M(8.0f));
                    yubVar.setImageLeft(12);
                    profileActivity.N2 = yubVar;
                } else if (i == profileActivity.b4) {
                    yubVar.o(R.drawable.msg_contact_add, ii6.L0(2131753038), false);
                    yubVar.g(eyb.p6, eyb.o6);
                } else if (i == profileActivity.d4) {
                    yubVar.o(R.drawable.msg_groups_create, ii6.L0(2131754365), false);
                } else if (i == profileActivity.f4) {
                    yubVar.p(ii6.L0(2131743787), new pm(bm.M(24.0f), bm.M(24.0f), wt8.d().f), true);
                    yubVar.setImageLeft(23);
                } else if (i == profileActivity.g4) {
                    i12 = ((e) profileActivity).currentAccount;
                    e7b t = e7b.t(i12);
                    long j = t.m().amount;
                    String L07 = ii6.L0(2131748322);
                    CharSequence charSequence3 = str14;
                    if (t.e) {
                        charSequence3 = str14;
                        if (j > 0) {
                            charSequence3 = k9b.I0(t.m(), 0.85f, ' ');
                        }
                    }
                    yubVar.t(L07, charSequence3, new pm(bm.M(24.0f), bm.M(24.0f), wt8.d().h), true);
                    yubVar.setImageLeft(23);
                } else if (i == profileActivity.h4) {
                    i11 = ((e) profileActivity).currentAccount;
                    e7b I = e7b.I(i11);
                    long j3 = I.m().amount;
                    String L08 = ii6.L0(2131748011);
                    CharSequence charSequence4 = str14;
                    if (I.e) {
                        charSequence4 = str14;
                        if (j3 > 0) {
                            charSequence4 = k9b.I0(I.m(), 0.85f, ' ');
                        }
                    }
                    yubVar.s(L08, charSequence4, R.drawable.settings_gram_24, true);
                    yubVar.setImageLeft(23);
                } else if (i == profileActivity.i4) {
                    yubVar.o(R.drawable.menu_shop, ii6.L0(2131743808), true);
                    yubVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    yubVar.o(R.drawable.menu_gift, ii6.L0(2131745273), false);
                    yubVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = ii6.L0(2131752984);
                        cs0 cs0Var = profileActivity.t2;
                        if (cs0Var == null || !cs0Var.f()) {
                            str11 = L09;
                            z9 = false;
                        } else {
                            str11 = L09;
                            z9 = true;
                        }
                        int F2 = F(eyb.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        yubVar.m(str11, z9, R.drawable.filled_access_location, F2, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = ii6.L0(2131752986);
                            dq0 dq0Var = profileActivity.u2;
                            yubVar.m(L010, dq0Var != null && dq0Var.e, R.drawable.filled_access_fingerprint, F(eyb.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = ii6.L0(2131752985);
                                TLRPC.UserFull userFull4 = profileActivity.w2;
                                if (userFull4 == null || !userFull4.bot_can_manage_emoji_status) {
                                    str10 = L011;
                                    z7 = false;
                                } else {
                                    str10 = L011;
                                    z7 = true;
                                }
                                int F3 = F(eyb.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z8 = false;
                                        yubVar.m(str10, z7, R.drawable.filled_access_sleeping, F3, z8);
                                    }
                                }
                                z8 = true;
                                yubVar.m(str10, z7, R.drawable.filled_access_sleeping, F3, z8);
                            }
                        }
                    }
                }
                gzb.U(yubVar.c, eyb.C6, l09Var2);
                break;
            case 6:
                dx7 dx7Var = (dx7) view;
                if (i == profileActivity.O3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences w1 = mj7.w1(i17);
                    long j4 = profileActivity.i1;
                    if (j4 == 0) {
                        j4 = profileActivity.e1;
                        if (j4 == 0) {
                            j4 = -profileActivity.f1;
                        }
                    }
                    String p2 = qx7.p(j4, profileActivity.g1, false);
                    boolean z23 = w1.getBoolean("custom_" + p2, false);
                    boolean contains = w1.contains("notify2_" + p2);
                    int g = e37.g("notify2_", p2, w1, 0);
                    int g2 = e37.g("notifyuntil_", p2, w1, 0);
                    if (g == 3 && g2 != Integer.MAX_VALUE) {
                        int currentTime = g2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str12 = z23 ? ii6.L0(2131747560) : ii6.L0(2131747534);
                            z13 = true;
                        } else {
                            if (currentTime < 3600) {
                                str12 = ii6.Y(2131742322, "WillUnmuteIn", ii6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str12 = ii6.Y(2131742322, "WillUnmuteIn", ii6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str12 = ii6.Y(2131742322, "WillUnmuteIn", ii6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            } else {
                                z13 = false;
                                str12 = null;
                            }
                            z13 = false;
                        }
                    } else if (g == 0) {
                        if (!contains) {
                            z12 = profileActivity.getNotificationsController().w(j4);
                            if (z12) {
                                L03 = ii6.L0(2131747536);
                            } else if (z23) {
                                str12 = ii6.L0(2131747560);
                                z13 = z12;
                            } else {
                                L03 = ii6.L0(2131747534);
                            }
                            str12 = L03;
                            z13 = z12;
                        }
                        z12 = true;
                        if (z12) {
                        }
                        str12 = L03;
                        z13 = z12;
                    } else {
                        if (g != 1) {
                            z12 = false;
                            if (z12) {
                            }
                            str12 = L03;
                            z13 = z12;
                        }
                        z12 = true;
                        if (z12) {
                        }
                        str12 = L03;
                        z13 = z12;
                    }
                    if (str12 == null) {
                        str12 = ii6.L0(2131747536);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str12 = String.format(Locale.US, ii6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str12, Integer.valueOf(hashSet.size()));
                    }
                    dx7Var.setAnimationsEnabled(profileActivity.r5);
                    dx7Var.b(ii6.L0(2131747566), str12, 0, z13, 0, false, profileActivity.l4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                clc clcVar = (clc) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.U4;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.x4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.x4);
                } catch (Exception e) {
                    cg4.f(e);
                    chatParticipant = null;
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str18 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = ii6.L0(2131752391);
                            }
                            z17 = true;
                            z18 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = ii6.L0(2131752489);
                            }
                            z19 = channelParticipant.promoted_by == profileActivity.getUserConfig().e();
                            z17 = true;
                            z18 = false;
                            z16 = z18;
                            z15 = z19;
                            str13 = str18;
                            z14 = z17;
                        } else {
                            z17 = false;
                            z18 = false;
                        }
                        z19 = false;
                        z16 = z18;
                        z15 = z19;
                        str13 = str18;
                        z14 = z17;
                    } else {
                        String str19 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str19)) {
                                str19 = ii6.L0(2131752391);
                            }
                            str13 = str19;
                            z14 = true;
                            z15 = false;
                            z16 = true;
                        } else {
                            if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                                if (TextUtils.isEmpty(str19)) {
                                    str19 = ii6.L0(2131752489);
                                }
                                z15 = chatParticipant.inviter_id == profileActivity.getUserConfig().e();
                                str13 = str19;
                                z14 = true;
                            } else {
                                str13 = str19;
                                z14 = false;
                                z15 = false;
                            }
                            z16 = false;
                        }
                    }
                    TLRPC.User X15 = profileActivity.getMessagesController().X1(Long.valueOf(chatParticipant.user_id));
                    clcVar.a(str13, z14, z16, tlc.D(X15) && bf2.h(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1))), new cz5(this, X15, str13, z14, z16, z15, (byte) 1));
                    clcVar.e(X15, i != profileActivity.y4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                nla nlaVar = (nla) view;
                if (i == profileActivity.d3) {
                    nlaVar.setType(1);
                    break;
                } else if (i == profileActivity.b3) {
                    nlaVar.setType(0);
                    break;
                } else if (i == profileActivity.Z2) {
                    nlaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((ovb) view).setText(ii6.L0(2131753141));
                break;
            case 20:
                ((cvb) view).f(ii6.L0(2131747566), !profileActivity.getMessagesController().o2(profileActivity.a(), profileActivity.g1), false);
                break;
            case 21:
                w39 w39Var = (w39) view;
                TLRPC.UserFull userFull5 = profileActivity.w2;
                w39Var.a(userFull5 != null ? userFull5.business_location : null, profileActivity.N3 < 0 && !profileActivity.s1);
                break;
            case 22:
                r39 r39Var = (r39) view;
                r39Var.setOnTimezoneSwitchClick(new n09(this, (byte) 1));
                TLRPC.UserFull userFull6 = profileActivity.w2;
                r39Var.a(userFull6 != null ? userFull6.business_work_hours : null, profileActivity.R4, profileActivity.S4, (profileActivity.N3 < 0 && !profileActivity.s1) || profileActivity.Q3 >= 0);
                break;
            case 23:
                a29 a29Var = (a29) view;
                TLRPC.Chat M03 = profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.w2.personal_channel_id));
                z19 z19Var = profileActivity.x2;
                a29Var.a(z19Var != null ? z19Var.d : null, M03);
                break;
            case 26:
                ovb ovbVar = (ovb) view;
                ovbVar.setLinkTextRippleColor(null);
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
                        ovbVar.setFixedSize(0);
                        TLRPC.User X18 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                        boolean z24 = (X18 != null && X18.bot && X18.bot_can_edit) ? z20 : false;
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        if (profileActivity.l4 >= 0) {
                            spannableStringBuilder4.append(bm.S2(ii6.L0(z24 ? 2131746347 : 2131746349), new ic8((byte) 4, (Object) this, z24)));
                            if (botVerification != null || l != null) {
                                spannableStringBuilder4.append("\n\n\n");
                            }
                        }
                        if (botVerification != null) {
                            spannableStringBuilder4.append("x");
                            spannableStringBuilder4.setSpan(new bn(botVerification.icon, ovbVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            SpannableString spannableString2 = new SpannableString(bb7.h0(botVerification.description, false));
                            try {
                                bm.c(spannableString2, z20 ? 1 : 0, false, false);
                                for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                    int spanStart = spannableString2.getSpanStart(uRLSpan);
                                    int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                    String url = uRLSpan.getURL();
                                    spannableString2.removeSpan(uRLSpan);
                                    spannableString2.setSpan(new q09(this, url, url), spanStart, spanEnd, 33);
                                }
                            } catch (Exception e2) {
                                cg4.f(e2);
                            }
                            spannableStringBuilder4.append((CharSequence) spannableString2);
                        } else if (l != null && (X1 = profileActivity.getMessagesController().X1(l)) != null) {
                            int length = spannableStringBuilder4.length();
                            spannableStringBuilder4.append("</>");
                            spannableStringBuilder4.setSpan(new ip2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                            spannableStringBuilder4.append(" ");
                            spannableStringBuilder4.append(bm.P2(ii6.Z(2131746351, tlc.p(X1)), eyb.Rc, l09Var, new xz8((Object) this, (Object) l, (byte) 1), false));
                        }
                        if (X16 != null || X17 != null) {
                            if (spannableStringBuilder4.length() > 0) {
                                spannableStringBuilder4.append(charSequence2);
                            }
                            if (X16 != null) {
                                final long j5 = X16.id;
                                final byte b2 = 0;
                                spannableStringBuilder4.append(bm.P2(ii6.Z(2131746354, tlc.r(X16)), eyb.Rc, l09Var, new Runnable(this) { // from class: o09
                                    public final /* synthetic */ z09 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        long j6 = j5;
                                        z09 z09Var = this.b;
                                        switch (b3) {
                                            case 0:
                                                z09Var.f.presentFragment(ProfileActivity.b3(j6));
                                                break;
                                            default:
                                                z09Var.f.presentFragment(ProfileActivity.b3(j6));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                            if (X17 != null) {
                                if (X16 != null) {
                                    spannableStringBuilder4.append("\n");
                                }
                                final long j6 = X17.id;
                                final byte b3 = 1;
                                spannableStringBuilder4.append(bm.P2(ii6.Z(2131746355, tlc.r(X17)), eyb.Rc, l09Var, new Runnable(this) { // from class: o09
                                    public final /* synthetic */ z09 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        long j62 = j6;
                                        z09 z09Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                z09Var.f.presentFragment(ProfileActivity.b3(j62));
                                                break;
                                            default:
                                                z09Var.f.presentFragment(ProfileActivity.b3(j62));
                                                break;
                                        }
                                    }
                                }, false));
                            }
                        }
                        ovbVar.setLinkTextRippleColor(Integer.valueOf(eyb.p1(0.2f, F(eyb.v6))));
                        ovbVar.setText(spannableStringBuilder4);
                        break;
                    } else {
                        ovbVar.setFixedSize(14);
                        ovbVar.setText(null);
                        break;
                    }
                } else if (i == profileActivity.U3) {
                    TLRPC.User X19 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                    if (X19 == null || !X19.bot || !X19.bot_can_edit) {
                        ovbVar.setFixedSize(0);
                        String r = tlc.r(X19);
                        TLRPC.UserFull userFull9 = profileActivity.w2;
                        ovbVar.setText(ii6.Z(2131746357, r, fc.K0((userFull9 == null || (starrefprogram = userFull9.starref_program) == null) ? 0 : starrefprogram.commission_permille)));
                        break;
                    } else {
                        ovbVar.setFixedSize(0);
                        String r2 = tlc.r(X19);
                        TLRPC.UserFull userFull10 = profileActivity.w2;
                        ovbVar.setText(ii6.Z(2131746356, r2, fc.K0((userFull10 == null || (starrefprogram2 = userFull10.starref_program) == null) ? 0 : starrefprogram2.commission_permille)));
                        break;
                    }
                }
                break;
            case 27:
                cc ccVar = (cc) view;
                ccVar.a(F(eyb.dk), R.drawable.filled_affiliate, ii6.L0(2131746358), null);
                TLRPC.UserFull userFull11 = profileActivity.w2;
                ccVar.setPercent((userFull11 == null || (starrefprogram3 = userFull11.starref_program) == null) ? null : fc.K0(starrefprogram3.commission_permille));
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(bm.M(16.0f), bm.M(10.0f), bm.M(16.0f), bm.M(10.0f));
                if (i == profileActivity.m4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    ip2 ip2Var = new ip2(R.drawable.round_warn);
                    ip2Var.d(bm.M(1.0f));
                    ip2Var.y = eyb.u0(eyb.fk, l09Var2);
                    profileActivity.q7 = ip2Var;
                    spannableStringBuilder5.setSpan(ip2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) ii6.Z(2131746263, tlc.l(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                lq2 lq2Var = (lq2) view;
                if (profileActivity.F2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    lq2Var.a(i19, profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.F2.linked_community_id)));
                    break;
                } else if (profileActivity.e1 != 0 && (X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    lq2Var.a(i18, profileActivity.getMessagesController().M0(Long.valueOf(X12.linked_community_id)));
                    break;
                }
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View u09Var;
        View view;
        View v09Var;
        View view2;
        ProfileActivity profileActivity = this.f;
        byte b = 0;
        Context context = this.d;
        l09 l09Var = this.c;
        switch (i) {
            case 1:
                view = new wl5(this.d, eyb.F6, 18, 7, false, l09Var);
                u09Var = view;
                break;
            case 2:
            case 19:
            case sv7.S /* 30 */:
                s09 s09Var = new s09(18, l09Var, this.d, i == 30, i == 19);
                s09Var.setContentDescriptionValueFirst(true);
                view = s09Var;
                u09Var = view;
                break;
            case 3:
                t09 t09Var = new t09(this, context, profileActivity, l09Var);
                profileActivity.B6 = t09Var;
                view2 = t09Var;
                u09Var = view2;
                break;
            case 4:
                view2 = new cb2(this, context, l09Var);
                u09Var = view2;
                break;
            case 5:
                View hs3Var = new hs3(context, l09Var);
                hs3Var.setPadding(bm.M(20.0f), bm.M(4.0f), 0, 0);
                u09Var = hs3Var;
                break;
            case 6:
                u09Var = new u09(context, 18, 70, false, l09Var);
                break;
            case 7:
                u09Var = new ama(context, (qs9) null);
                break;
            case 8:
                view = new clc(profileActivity.z4 == -1 ? 9 : 6, 0, l09Var, this.d, true, false);
                u09Var = view;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                ovb ovbVar = new ovb(10, l09Var, context);
                ovbVar.getTextView().setGravity(1);
                gzb.X(ovbVar.getTextView(), eyb.u6, l09Var);
                ovbVar.getTextView().setMovementMethod(null);
                ovbVar.setText(bm.D0());
                ovbVar.getTextView().setPadding(0, bm.M(14.0f), 0, bm.M(14.0f));
                u09Var = ovbVar;
                break;
            case 11:
            case 31:
                v09Var = new v09(context, bm.M(i == 31 ? 12.0f : 6.0f));
                v09Var.setTag(-33024);
                u09Var = v09Var;
                break;
            case 12:
                v09Var = new w09(this, context);
                v09Var.setBackground(new ColorDrawable(0));
                v09Var.setTag(-33024);
                u09Var = v09Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view3 = profileActivity.O;
                view3.setTag(-33024);
                u09Var = view3;
                break;
            case 15:
                view2 = new y09(this, context, l09Var);
                u09Var = view2;
                break;
            case 17:
                u09Var = new ovb(context, l09Var);
                break;
            case 18:
            case 24:
                u09Var = new g49(context, i == 18 ? 0 : 1, l09Var);
                break;
            case 20:
                u09Var = new cvb(18, l09Var, context, false);
                break;
            case 21:
                u09Var = new w39(context, l09Var);
                break;
            case 22:
                u09Var = new x09(context, l09Var);
                break;
            case 23:
                u09Var = new p09(profileActivity, l09Var);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                o61 o61Var = new o61(l09Var, context, true);
                o61Var.f();
                o61Var.i(ii6.M0(2131746350, null), false, true);
                o61Var.setOnClickListener(new n09(this, b));
                frameLayout.addView(o61Var, j3f.d(-1, 48.0f, sv7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view2 = frameLayout;
                u09Var = view2;
                break;
            case 26:
                u09Var = new ovb(context, l09Var);
                break;
            case 27:
                u09Var = new cc(context, l09Var);
                break;
            case 28:
                View n82Var = new n82(context, (byte) 21);
                n82Var.setTag(-33024);
                u09Var = n82Var;
                break;
            case 32:
                u09Var = new m19(profileActivity, context);
                break;
            case 33:
                u09Var = new lq2(context, l09Var);
                break;
        }
        if (i != 13) {
            u09Var.setLayoutParams(new rg9(-1, -2));
        }
        return new of9(u09Var);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        View view = fh9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof ivb) {
            ((ivb) view).a.setLoading(profileActivity.o5);
            ((ivb) view).b.setLoading(profileActivity.o5);
        }
    }

    @Override // jg9
    public final void z(fh9 fh9Var) {
        View view = fh9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}
