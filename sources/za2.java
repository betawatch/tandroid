// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class za2 extends e implements hs5, ut7 {
    public TLRPC.TL_chatBannedRights A0;
    public TLRPC.TL_chatBannedRights B0;
    public final long C0;
    public TLRPC.User D0;
    public LinearLayout E;
    public TLRPC.UserFull E0;
    public EditTextBoldCursor F;
    public boolean F0;
    public LinearLayout G;
    public boolean G0;
    public xja H;
    public boolean H0;
    public ksb I;
    public boolean I0;
    public ksb J;
    public boolean J0;
    public ksb K;
    public boolean K0;
    public ksb L;
    public TLRPC.ChatReactions L0;
    public z98 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public ksb N;
    public boolean N0;
    public ksb O;
    public boolean O0;
    public ksb P;
    public boolean P0;
    public atb Q;
    public final ArrayList Q0;
    public ksb R;
    public final wa2 R0;
    public LinearLayout S;
    public d99 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public ksb U;
    public ksb V;
    public ksb W;
    public ksb X;
    public ksb Y;
    public ksb Z;
    public dta a;
    public ksb a0;
    public wd b;
    public ksb b0;
    public UndoView c;
    public xa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public pc0 e;
    public iub e0;
    public e91 f;
    public ksb f0;
    public ksb g0;
    public AnimatorSet h;
    public up2 h0;
    public atb i0;
    public ksb j0;
    public atb k0;
    public ksb l0;
    public ksb m0;
    public RadialProgressView n;
    public ksb n0;
    public ksb o0;
    public ksb p0;
    public ksb q0;
    public final uc0 r;
    public ksb r0;
    public final is5 s;
    public atb s0;
    public atb t0;
    public ksb u0;
    public TLRPC.FileLocation v0;
    public tw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public q5a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public za2(Bundle bundle) {
        super(bundle);
        this.Q0 = new ArrayList();
        this.R0 = new wa2(this);
        this.r = new uc0((nvb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 == 0) {
            this.s = new is5(0, false, false);
        } else {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            this.s = new is5((M0 == null || !se2.V(M0)) ? 2 : 1, true, true);
        }
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ti4 ti4Var = new ti4(10);
        ti4Var.a.setTypeface(ul.p1("fonts/num.otf"));
        ti4Var.f = svb.x0(null, svb.Ak, false);
        ti4Var.n = false;
        spannableStringBuilder.setSpan(ti4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String e0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_username tL_username = arrayList.get(i);
            i++;
            TLRPC.TL_username tL_username2 = tL_username;
            if (tL_username2.active) {
                return tL_username2.username;
            }
        }
        return null;
    }

    @Override // hs5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // hs5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // hs5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
    }

    public final boolean c0(boolean z) {
        tw3 tw3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        byte b = 1;
        byte b2 = 0;
        String str3 = "";
        if (this.C0 != 0) {
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            tw3 tw3Var2 = this.w;
            if ((tw3Var2 != null && !this.D0.first_name.equals(tw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fg6.M0(2131743323, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131752957, null);
                    alertDialog$Builder.j(fg6.M0(2131754201, null), new ta2(this, b2));
                    alertDialog$Builder.g(fg6.M0(2131747255, null), new ta2(this, b));
                    showDialog(wdVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && se2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((tw3Var = this.w) != null && !this.x0.title.equals(tw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fg6.M0(2131743323, "UserRestrictionsApplyChanges");
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M02;
                if (this.J0) {
                    wdVar2.U = fg6.M0(2131752264, "ChannelSettingsChangedAlert");
                } else {
                    wdVar2.U = fg6.M0(2131749148, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(fg6.M0(2131754201, "ApplyTheme"), new ta2(this, (byte) 2));
                alertDialog$Builder2.g(fg6.M0(2131747255, "PassportDiscard"), new ta2(this, (byte) 3));
                showDialog(wdVar2);
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x09e7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0a14  */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v23 */
    /* JADX WARN: Type inference failed for: r23v24 */
    /* JADX WARN: Type inference failed for: r23v4, types: [boolean] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        ?? r23;
        final za2 za2Var;
        int i;
        CharSequence charSequence;
        mz0 mz0Var;
        int i2;
        Context context2;
        mwb mwbVar;
        int i3;
        int i4;
        int i5;
        boolean z;
        CharSequence b1;
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        TLRPC.User user;
        final za2 za2Var2;
        long j;
        final long j2;
        boolean z2;
        String format;
        int i6;
        ksb ksbVar;
        ksb ksbVar2;
        int i7;
        int i8;
        ksb ksbVar3;
        ksb ksbVar4;
        ksb ksbVar5;
        ksb ksbVar6;
        TLRPC.ChatFull chatFull;
        int i9;
        byte b;
        Context context3;
        final za2 za2Var3;
        byte b2;
        TLRPC.ChatFull chatFull2;
        TLRPC.ChatFull chatFull3;
        final byte b3 = 1;
        setHasOwnBackground(true);
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            tw3Var.q();
        }
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 24));
        mz0 mz0Var2 = new mz0(this, context, (byte) 2);
        mz0Var2.setOnTouchListener(new i12((byte) 3));
        this.fragmentView = mz0Var2;
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        q5a q5aVar = new q5a(context, this.x, this.resourceProvider, false);
        this.y = q5aVar;
        q5aVar.setFillViewport(true);
        this.y.setDrawBackground(true);
        mz0Var2.addView(this.y, n0f.c(-1.0f, -1));
        this.y.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        u1Var.setOrientation(1);
        this.simpleActionBar.setTitle(fg6.L0(2131752380));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.d;
        int i10 = svb.d6;
        qwb.h(i10, null, linearLayout2);
        u1Var.addView(this.d, n0f.o(-1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d.addView(frameLayout, n0f.o(-1, -2));
        pc0 pc0Var = new pc0((byte) 3, context, this);
        this.e = pc0Var;
        pc0Var.setRoundRadius(this.F0 ? ul.M(16.0f) : ul.M(32.0f));
        byte b4 = 4;
        if (this.D0 != null || se2.d(this.x0)) {
            pc0 pc0Var2 = this.e;
            boolean z3 = fg6.a0;
            frameLayout.addView(pc0Var2, n0f.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 16.0f, 12.0f, z3 ? 16.0f : 0.0f, 8.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            e91 e91Var = new e91(this, context, paint, b4);
            this.f = e91Var;
            boolean z4 = fg6.a0;
            frameLayout.addView(e91Var, n0f.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 8.0f));
            RadialProgressView radialProgressView = new RadialProgressView(context);
            this.n = radialProgressView;
            radialProgressView.setSize(ul.M(30.0f));
            this.n.setProgressColor(-1);
            this.n.setNoProgress(false);
            RadialProgressView radialProgressView2 = this.n;
            boolean z5 = fg6.a0;
            frameLayout.addView(radialProgressView2, n0f.d(64, 64.0f, (z5 ? 5 : 3) | 48, z5 ? 0.0f : 16.0f, 12.0f, z5 ? 16.0f : 0.0f, 8.0f));
            s0(false, false);
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b3;
                    byte b6 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b5) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j3 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j3 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j3));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = za2Var4.w0;
                            ksb ksbVar7 = za2Var4.I;
                            boolean z6 = ksbVar7 != null && ksbVar7.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j4;
                            ob2Var.o0 = z6;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M02;
                            hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b6);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
        } else {
            pc0 pc0Var3 = this.e;
            boolean z6 = fg6.a0;
            frameLayout.addView(pc0Var3, n0f.d(64, 64.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 16.0f, 12.0f, z6 ? 16.0f : 0.0f, 12.0f));
        }
        tw3 tw3Var2 = new tw3(context, mz0Var2, this);
        this.w = tw3Var2;
        long j3 = this.C0;
        if (j3 != 0) {
            r23 = 0;
            tw3Var2.setHint(fg6.L0(2131752998));
        } else if (this.J0) {
            tw3Var2.setHint(fg6.M0(2131751082, "EnterChannelName"));
            r23 = false;
        } else {
            tw3Var2.setHint(fg6.M0(2131749169, "GroupName"));
            r23 = false;
        }
        tw3 tw3Var3 = this.w;
        TLRPC.Chat chat = this.x0;
        tw3Var3.setEnabled((chat != null || se2.d(chat)) ? true : r23);
        tw3 tw3Var4 = this.w;
        tw3Var4.setFocusable(tw3Var4.isEnabled());
        this.w.getEditText().addTextChangedListener(new d7(this, (byte) 10));
        InputFilter[] inputFilterArr = new InputFilter[1];
        inputFilterArr[r23] = new InputFilter.LengthFilter(128);
        this.w.setFilters(inputFilterArr);
        tw3 tw3Var5 = this.w;
        boolean z7 = fg6.a0;
        frameLayout.addView(tw3Var5, n0f.d(-1, -2.0f, 16, z7 ? 5.0f : 96.0f, 0.0f, z7 ? 96.0f : 5.0f, 0.0f));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setOrientation(1);
        u1Var.addView(this.E, n0f.o(-1, -2));
        final byte b5 = 12;
        if (this.D0 != null || se2.d(this.x0)) {
            xa2 xa2Var = new xa2(context);
            this.c0 = xa2Var;
            qwb.Q(xa2Var, svb.M0(r23), null, qwb.M(svb.i6));
            this.c0.g(svb.v6, svb.u6);
            this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b5;
                    byte b6 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                        int i11 = chatPhoto2.dc_id;
                                        if (i11 != 0) {
                                            chatPhoto2.photo_big.dc_id = i11;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i12 = userProfilePhoto2.dc_id;
                                        if (i12 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i12;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j4 = za2Var4.w0;
                            ksb ksbVar7 = za2Var4.I;
                            boolean z62 = ksbVar7 != null && ksbVar7.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j4;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M02;
                            hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b6);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            this.E.addView(this.c0, n0f.o(-1, -2));
        }
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.F = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        qwb.E(this.F, svb.H6);
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        int i11 = svb.G6;
        qwb.X(editTextBoldCursor2, i11, null);
        int i12 = r23;
        this.F.setPadding(i12, i12, i12, ul.M(6.0f));
        this.F.setBackgroundDrawable(null);
        this.F.setGravity(fg6.a0 ? 5 : 3);
        this.F.setInputType(180225);
        byte b6 = 6;
        this.F.setImeOptions(6);
        this.F.setEnabled(this.D0 != null || se2.d(this.x0));
        EditTextBoldCursor editTextBoldCursor3 = this.F;
        editTextBoldCursor3.setFocusable(editTextBoldCursor3.isEnabled());
        this.F.setFilters(new InputFilter[]{new InputFilter.LengthFilter(yt7.d4)});
        this.F.setHint(fg6.M0(2131751418, "DescriptionOptionalPlaceholder"));
        qwb.u(this.F, i11);
        this.F.setCursorSize(ul.M(20.0f));
        this.F.setCursorWidth(1.5f);
        boolean isEnabled = this.F.isEnabled();
        LinearLayout linearLayout4 = this.E;
        EditTextBoldCursor editTextBoldCursor4 = this.F;
        if (isEnabled) {
            linearLayout4.addView(editTextBoldCursor4, n0f.k(23.0f, 15.0f, 23.0f, 9.0f, -1, -2));
        } else {
            linearLayout4.addView(editTextBoldCursor4, n0f.k(23.0f, 12.0f, 23.0f, 6.0f, -1, -2));
        }
        this.F.setOnEditorActionListener(new t6(this, b6));
        this.F.addTextChangedListener(new mj1((byte) 1));
        xja xjaVar = new xja(context);
        this.H = xjaVar;
        u1Var.addView(xjaVar, n0f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.G = linearLayout5;
        linearLayout5.setOrientation(1);
        u1Var.addView(this.G, n0f.o(-1, -2));
        TLRPC.Chat chat2 = this.x0;
        if (chat2 != null) {
            if (chat2.megagroup && ((chatFull3 = this.y0) == null || chatFull3.can_set_location)) {
                ksb ksbVar7 = new ksb(context);
                this.I = ksbVar7;
                qwb.Q(ksbVar7, svb.M0(true), qwb.M(i10), qwb.M(svb.i6));
                this.G.addView(this.I, n0f.o(-1, -2));
                final byte b7 = 15;
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b7;
                        byte b62 = 4;
                        sr5 sr5Var = null;
                        za2 za2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", za2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                wh2 wh2Var = new wh2(bundle);
                                wh2Var.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var);
                                break;
                            case 1:
                                wa2 wa2Var = za2Var4.R0;
                                long j32 = za2Var4.C0;
                                if (!za2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", za2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                wh2 wh2Var2 = new wh2(bundle2);
                                wh2Var2.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var2);
                                break;
                            case 3:
                                za2Var4.presentFragment(new uv0(za2Var4.w0));
                                break;
                            case 4:
                                za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                break;
                            case 5:
                                za2Var4.presentFragment(new dh1(za2Var4.x0));
                                break;
                            case 6:
                                za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", za2Var4.C0);
                                za2Var4.presentFragment(new cg1(bundle3));
                                break;
                            case 8:
                                za2Var4.presentFragment(new ec(za2Var4.C0));
                                break;
                            case 9:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                break;
                            case 10:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                break;
                            case 11:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                break;
                            case 12:
                                za2Var4.n0();
                                break;
                            case 13:
                                za2Var4.i0();
                                break;
                            case 14:
                                za2 za2Var5 = this.b;
                                xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ul.J1(za2Var4)) {
                                    lh6 lh6Var = new lh6(4);
                                    lh6Var.m0 = -za2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                    za2Var4.presentFragment(lh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = za2Var4.w0;
                                ksb ksbVar72 = za2Var4.I;
                                boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                ob2 ob2Var = new ob2(null);
                                ob2Var.N = new ArrayList();
                                ob2Var.O = new ArrayList();
                                ob2Var.Q = new ArrayList();
                                ob2Var.d0 = true;
                                ob2Var.g0 = new ArrayList();
                                ob2Var.p0 = new HashMap();
                                ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                ob2Var.t0 = false;
                                ob2Var.a0 = j4;
                                ob2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                ob2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ob2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ob2Var.d0(false);
                                    }
                                }
                                za2Var4.presentFragment(ob2Var);
                                break;
                            case 17:
                                long j5 = za2Var4.w0;
                                hc2 hc2Var = new hc2(null);
                                hc2Var.w = new ArrayList();
                                hc2Var.P = false;
                                hc2Var.Q = false;
                                hc2Var.F = j5;
                                TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                hc2Var.f = M02;
                                hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                                hc2Var.h = za2Var4.y0;
                                za2Var4.presentFragment(hc2Var);
                                break;
                            case 18:
                                eq8 eq8Var = new eq8(za2Var4.w0);
                                eq8Var.s = new ta2(za2Var4, b62);
                                za2Var4.presentFragment(eq8Var);
                                break;
                            case 19:
                                za2Var4.f0();
                                break;
                            case 20:
                                mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                mg5Var.c = za2Var4.M0;
                                mg5Var.m0 = za2Var4;
                                za2Var4.presentFragment(mg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", za2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                wh2 wh2Var3 = new wh2(bundle4);
                                wh2Var3.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var3);
                                break;
                            case 22:
                                to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                to6Var.m0(chatFull7, chatFull7.exported_invite);
                                za2Var4.presentFragment(to6Var);
                                break;
                            case 23:
                                if (!se2.V(za2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", za2Var4.w0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                    ze2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ze2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ze2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    za2Var4.presentFragment(ze2Var);
                                    break;
                                } else {
                                    za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ez6.j(9, "chatMode");
                                j6.putLong("chat_id", za2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                za2Var4.presentFragment(new gw1(j6));
                                break;
                        }
                    }
                });
            }
            if (this.x0.creator && ((chatFull2 = this.y0) == null || chatFull2.can_set_username)) {
                ksb ksbVar8 = new ksb(context);
                this.J = ksbVar8;
                qwb.Q(ksbVar8, svb.M0(true), qwb.M(i10), qwb.M(svb.i6));
                this.G.addView(this.J, n0f.o(-1, -2));
                final byte b8 = 16;
                this.J.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b8;
                        byte b62 = 4;
                        sr5 sr5Var = null;
                        za2 za2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", za2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                wh2 wh2Var = new wh2(bundle);
                                wh2Var.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var);
                                break;
                            case 1:
                                wa2 wa2Var = za2Var4.R0;
                                long j32 = za2Var4.C0;
                                if (!za2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", za2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                wh2 wh2Var2 = new wh2(bundle2);
                                wh2Var2.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var2);
                                break;
                            case 3:
                                za2Var4.presentFragment(new uv0(za2Var4.w0));
                                break;
                            case 4:
                                za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                break;
                            case 5:
                                za2Var4.presentFragment(new dh1(za2Var4.x0));
                                break;
                            case 6:
                                za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", za2Var4.C0);
                                za2Var4.presentFragment(new cg1(bundle3));
                                break;
                            case 8:
                                za2Var4.presentFragment(new ec(za2Var4.C0));
                                break;
                            case 9:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                break;
                            case 10:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                break;
                            case 11:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                break;
                            case 12:
                                za2Var4.n0();
                                break;
                            case 13:
                                za2Var4.i0();
                                break;
                            case 14:
                                za2 za2Var5 = this.b;
                                xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ul.J1(za2Var4)) {
                                    lh6 lh6Var = new lh6(4);
                                    lh6Var.m0 = -za2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                    za2Var4.presentFragment(lh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = za2Var4.w0;
                                ksb ksbVar72 = za2Var4.I;
                                boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                ob2 ob2Var = new ob2(null);
                                ob2Var.N = new ArrayList();
                                ob2Var.O = new ArrayList();
                                ob2Var.Q = new ArrayList();
                                ob2Var.d0 = true;
                                ob2Var.g0 = new ArrayList();
                                ob2Var.p0 = new HashMap();
                                ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                ob2Var.t0 = false;
                                ob2Var.a0 = j4;
                                ob2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                ob2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ob2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ob2Var.d0(false);
                                    }
                                }
                                za2Var4.presentFragment(ob2Var);
                                break;
                            case 17:
                                long j5 = za2Var4.w0;
                                hc2 hc2Var = new hc2(null);
                                hc2Var.w = new ArrayList();
                                hc2Var.P = false;
                                hc2Var.Q = false;
                                hc2Var.F = j5;
                                TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                hc2Var.f = M02;
                                hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                                hc2Var.h = za2Var4.y0;
                                za2Var4.presentFragment(hc2Var);
                                break;
                            case 18:
                                eq8 eq8Var = new eq8(za2Var4.w0);
                                eq8Var.s = new ta2(za2Var4, b62);
                                za2Var4.presentFragment(eq8Var);
                                break;
                            case 19:
                                za2Var4.f0();
                                break;
                            case 20:
                                mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                mg5Var.c = za2Var4.M0;
                                mg5Var.m0 = za2Var4;
                                za2Var4.presentFragment(mg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", za2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                wh2 wh2Var3 = new wh2(bundle4);
                                wh2Var3.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var3);
                                break;
                            case 22:
                                to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                to6Var.m0(chatFull7, chatFull7.exported_invite);
                                za2Var4.presentFragment(to6Var);
                                break;
                            case 23:
                                if (!se2.V(za2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", za2Var4.w0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                    ze2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ze2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ze2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    za2Var4.presentFragment(ze2Var);
                                    break;
                                } else {
                                    za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ez6.j(9, "chatMode");
                                j6.putLong("chat_id", za2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                za2Var4.presentFragment(new gw1(j6));
                                break;
                        }
                    }
                });
            }
            if (se2.T(this.x0) && ((this.J0 && se2.y(1, this.x0)) || (!this.J0 && se2.y(0, this.x0)))) {
                ksb ksbVar9 = new ksb(context);
                this.K = ksbVar9;
                qwb.Q(ksbVar9, svb.M0(true), qwb.M(i10), qwb.M(svb.i6));
                this.G.addView(this.K, n0f.o(-1, -2));
                final byte b9 = 17;
                this.K.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        byte b62 = 4;
                        sr5 sr5Var = null;
                        za2 za2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", za2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                wh2 wh2Var = new wh2(bundle);
                                wh2Var.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var);
                                break;
                            case 1:
                                wa2 wa2Var = za2Var4.R0;
                                long j32 = za2Var4.C0;
                                if (!za2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", za2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                wh2 wh2Var2 = new wh2(bundle2);
                                wh2Var2.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var2);
                                break;
                            case 3:
                                za2Var4.presentFragment(new uv0(za2Var4.w0));
                                break;
                            case 4:
                                za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                break;
                            case 5:
                                za2Var4.presentFragment(new dh1(za2Var4.x0));
                                break;
                            case 6:
                                za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", za2Var4.C0);
                                za2Var4.presentFragment(new cg1(bundle3));
                                break;
                            case 8:
                                za2Var4.presentFragment(new ec(za2Var4.C0));
                                break;
                            case 9:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                break;
                            case 10:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                break;
                            case 11:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                break;
                            case 12:
                                za2Var4.n0();
                                break;
                            case 13:
                                za2Var4.i0();
                                break;
                            case 14:
                                za2 za2Var5 = this.b;
                                xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ul.J1(za2Var4)) {
                                    lh6 lh6Var = new lh6(4);
                                    lh6Var.m0 = -za2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                    za2Var4.presentFragment(lh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = za2Var4.w0;
                                ksb ksbVar72 = za2Var4.I;
                                boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                ob2 ob2Var = new ob2(null);
                                ob2Var.N = new ArrayList();
                                ob2Var.O = new ArrayList();
                                ob2Var.Q = new ArrayList();
                                ob2Var.d0 = true;
                                ob2Var.g0 = new ArrayList();
                                ob2Var.p0 = new HashMap();
                                ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                ob2Var.t0 = false;
                                ob2Var.a0 = j4;
                                ob2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                ob2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ob2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ob2Var.d0(false);
                                    }
                                }
                                za2Var4.presentFragment(ob2Var);
                                break;
                            case 17:
                                long j5 = za2Var4.w0;
                                hc2 hc2Var = new hc2(null);
                                hc2Var.w = new ArrayList();
                                hc2Var.P = false;
                                hc2Var.Q = false;
                                hc2Var.F = j5;
                                TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                hc2Var.f = M02;
                                hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                                hc2Var.h = za2Var4.y0;
                                za2Var4.presentFragment(hc2Var);
                                break;
                            case 18:
                                eq8 eq8Var = new eq8(za2Var4.w0);
                                eq8Var.s = new ta2(za2Var4, b62);
                                za2Var4.presentFragment(eq8Var);
                                break;
                            case 19:
                                za2Var4.f0();
                                break;
                            case 20:
                                mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                mg5Var.c = za2Var4.M0;
                                mg5Var.m0 = za2Var4;
                                za2Var4.presentFragment(mg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", za2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                wh2 wh2Var3 = new wh2(bundle4);
                                wh2Var3.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var3);
                                break;
                            case 22:
                                to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                to6Var.m0(chatFull7, chatFull7.exported_invite);
                                za2Var4.presentFragment(to6Var);
                                break;
                            case 23:
                                if (!se2.V(za2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", za2Var4.w0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                    ze2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ze2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ze2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    za2Var4.presentFragment(ze2Var);
                                    break;
                                } else {
                                    za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ez6.j(9, "chatMode");
                                j6.putLong("chat_id", za2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                za2Var4.presentFragment(new gw1(j6));
                                break;
                        }
                    }
                });
            }
            if (se2.V(this.x0) && this.J0 && se2.y(1, this.x0)) {
                ksb ksbVar10 = new ksb(context);
                this.L = ksbVar10;
                qwb.Q(ksbVar10, svb.M0(true), qwb.M(i10), qwb.M(svb.i6));
                this.L.s(fg6.L0(2131746771), "", R.drawable.msg_markunread, true);
                this.G.addView(this.L, n0f.o(-1, -2));
                final byte b10 = 18;
                this.L.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b10;
                        byte b62 = 4;
                        sr5 sr5Var = null;
                        za2 za2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", za2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                wh2 wh2Var = new wh2(bundle);
                                wh2Var.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var);
                                break;
                            case 1:
                                wa2 wa2Var = za2Var4.R0;
                                long j32 = za2Var4.C0;
                                if (!za2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", za2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                wh2 wh2Var2 = new wh2(bundle2);
                                wh2Var2.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var2);
                                break;
                            case 3:
                                za2Var4.presentFragment(new uv0(za2Var4.w0));
                                break;
                            case 4:
                                za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                break;
                            case 5:
                                za2Var4.presentFragment(new dh1(za2Var4.x0));
                                break;
                            case 6:
                                za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", za2Var4.C0);
                                za2Var4.presentFragment(new cg1(bundle3));
                                break;
                            case 8:
                                za2Var4.presentFragment(new ec(za2Var4.C0));
                                break;
                            case 9:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                break;
                            case 10:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                break;
                            case 11:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                break;
                            case 12:
                                za2Var4.n0();
                                break;
                            case 13:
                                za2Var4.i0();
                                break;
                            case 14:
                                za2 za2Var5 = this.b;
                                xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ul.J1(za2Var4)) {
                                    lh6 lh6Var = new lh6(4);
                                    lh6Var.m0 = -za2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                    za2Var4.presentFragment(lh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = za2Var4.w0;
                                ksb ksbVar72 = za2Var4.I;
                                boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                ob2 ob2Var = new ob2(null);
                                ob2Var.N = new ArrayList();
                                ob2Var.O = new ArrayList();
                                ob2Var.Q = new ArrayList();
                                ob2Var.d0 = true;
                                ob2Var.g0 = new ArrayList();
                                ob2Var.p0 = new HashMap();
                                ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                ob2Var.t0 = false;
                                ob2Var.a0 = j4;
                                ob2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                ob2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ob2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ob2Var.d0(false);
                                    }
                                }
                                za2Var4.presentFragment(ob2Var);
                                break;
                            case 17:
                                long j5 = za2Var4.w0;
                                hc2 hc2Var = new hc2(null);
                                hc2Var.w = new ArrayList();
                                hc2Var.P = false;
                                hc2Var.Q = false;
                                hc2Var.F = j5;
                                TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                hc2Var.f = M02;
                                hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                                hc2Var.h = za2Var4.y0;
                                za2Var4.presentFragment(hc2Var);
                                break;
                            case 18:
                                eq8 eq8Var = new eq8(za2Var4.w0);
                                eq8Var.s = new ta2(za2Var4, b62);
                                za2Var4.presentFragment(eq8Var);
                                break;
                            case 19:
                                za2Var4.f0();
                                break;
                            case 20:
                                mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                mg5Var.c = za2Var4.M0;
                                mg5Var.m0 = za2Var4;
                                za2Var4.presentFragment(mg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", za2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                wh2 wh2Var3 = new wh2(bundle4);
                                wh2Var3.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var3);
                                break;
                            case 22:
                                to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                to6Var.m0(chatFull7, chatFull7.exported_invite);
                                za2Var4.presentFragment(to6Var);
                                break;
                            case 23:
                                if (!se2.V(za2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", za2Var4.w0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                    ze2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ze2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ze2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    za2Var4.presentFragment(ze2Var);
                                    break;
                                } else {
                                    za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ez6.j(9, "chatMode");
                                j6.putLong("chat_id", za2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                za2Var4.presentFragment(new gw1(j6));
                                break;
                        }
                    }
                });
            }
            if (se2.V(this.x0) && se2.d(this.x0)) {
                i = i10;
                charSequence = "";
                mz0Var = mz0Var2;
                i9 = 12;
                b = 15;
                z98 z98Var = new z98(this.currentAccount, -this.x0.id, getResourceProvider(), context);
                this.M = z98Var;
                qwb.Q(z98Var, svb.M0(true), qwb.M(i), qwb.M(svb.i6));
                this.G.addView(this.M, n0f.o(-1, -2));
                final byte b11 = 19;
                this.M.setOnClickListener(new View.OnClickListener(this) { // from class: na2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b11;
                        byte b62 = 4;
                        sr5 sr5Var = null;
                        za2 za2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", za2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                wh2 wh2Var = new wh2(bundle);
                                wh2Var.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var);
                                break;
                            case 1:
                                wa2 wa2Var = za2Var4.R0;
                                long j32 = za2Var4.C0;
                                if (!za2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", za2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                wh2 wh2Var2 = new wh2(bundle2);
                                wh2Var2.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var2);
                                break;
                            case 3:
                                za2Var4.presentFragment(new uv0(za2Var4.w0));
                                break;
                            case 4:
                                za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                break;
                            case 5:
                                za2Var4.presentFragment(new dh1(za2Var4.x0));
                                break;
                            case 6:
                                za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", za2Var4.C0);
                                za2Var4.presentFragment(new cg1(bundle3));
                                break;
                            case 8:
                                za2Var4.presentFragment(new ec(za2Var4.C0));
                                break;
                            case 9:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                break;
                            case 10:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                break;
                            case 11:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                break;
                            case 12:
                                za2Var4.n0();
                                break;
                            case 13:
                                za2Var4.i0();
                                break;
                            case 14:
                                za2 za2Var5 = this.b;
                                xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ul.J1(za2Var4)) {
                                    lh6 lh6Var = new lh6(4);
                                    lh6Var.m0 = -za2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                    za2Var4.presentFragment(lh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j4 = za2Var4.w0;
                                ksb ksbVar72 = za2Var4.I;
                                boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                ob2 ob2Var = new ob2(null);
                                ob2Var.N = new ArrayList();
                                ob2Var.O = new ArrayList();
                                ob2Var.Q = new ArrayList();
                                ob2Var.d0 = true;
                                ob2Var.g0 = new ArrayList();
                                ob2Var.p0 = new HashMap();
                                ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                ob2Var.t0 = false;
                                ob2Var.a0 = j4;
                                ob2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                ob2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ob2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ob2Var.d0(false);
                                    }
                                }
                                za2Var4.presentFragment(ob2Var);
                                break;
                            case 17:
                                long j5 = za2Var4.w0;
                                hc2 hc2Var = new hc2(null);
                                hc2Var.w = new ArrayList();
                                hc2Var.P = false;
                                hc2Var.Q = false;
                                hc2Var.F = j5;
                                TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                hc2Var.f = M02;
                                hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                                hc2Var.h = za2Var4.y0;
                                za2Var4.presentFragment(hc2Var);
                                break;
                            case 18:
                                eq8 eq8Var = new eq8(za2Var4.w0);
                                eq8Var.s = new ta2(za2Var4, b62);
                                za2Var4.presentFragment(eq8Var);
                                break;
                            case 19:
                                za2Var4.f0();
                                break;
                            case 20:
                                mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                mg5Var.c = za2Var4.M0;
                                mg5Var.m0 = za2Var4;
                                za2Var4.presentFragment(mg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", za2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                wh2 wh2Var3 = new wh2(bundle4);
                                wh2Var3.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var3);
                                break;
                            case 22:
                                to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                to6Var.m0(chatFull7, chatFull7.exported_invite);
                                za2Var4.presentFragment(to6Var);
                                break;
                            case 23:
                                if (!se2.V(za2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", za2Var4.w0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                    ze2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ze2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ze2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    za2Var4.presentFragment(ze2Var);
                                    break;
                                } else {
                                    za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ez6.j(9, "chatMode");
                                j6.putLong("chat_id", za2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                za2Var4.presentFragment(new gw1(j6));
                                break;
                        }
                    }
                });
            } else {
                i = i10;
                charSequence = "";
                mz0Var = mz0Var2;
                i9 = 12;
                b = 15;
            }
            if (!se2.V(this.x0) || se2.Y(this.x0)) {
                context3 = context;
                i2 = i9;
                za2Var3 = this;
                b2 = b;
            } else {
                long j4 = -this.x0.id;
                ksb ksbVar11 = new ksb(23, this.resourceProvider, context, false, true);
                context3 = context;
                this.N = ksbVar11;
                qwb.Q(ksbVar11, svb.M0(true), qwb.M(i), qwb.M(svb.i6));
                this.N.n(R.drawable.msg_translate, fg6.L0(2131752425), this.x0.autotranslation);
                final byte b12 = 0;
                getMessagesController().G0().a(j4, new mkc(this) { // from class: ra2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = this;
                    }

                    @Override // mkc
                    public final void a(Object obj) {
                        byte b13 = b12;
                        za2 za2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b13) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    za2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < za2Var4.getMessagesController().n4.f2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                za2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                this.G.addView(this.N, n0f.o(-1, -2));
                b2 = b;
                i2 = 12;
                za2Var3 = this;
                this.N.setOnClickListener(new rg(this, new boolean[]{false}, j4, (byte) 2));
            }
            if (!za2Var3.J0 && se2.w(2, za2Var3.x0) && (se2.T(za2Var3.x0) || za2Var3.x0.creator)) {
                ksb ksbVar12 = new ksb(context3);
                za2Var3.O = ksbVar12;
                qwb.Q(ksbVar12, svb.M0(true), qwb.M(i), qwb.M(svb.i6));
                za2Var3.G.addView(za2Var3.O, n0f.o(-1, -2));
                za2Var3.O.setOnClickListener(new xc1(za2Var3, context3, b2));
            }
            if (se2.n0(za2Var3.x0) && se2.N(za2Var3.x0) && !se2.Y(za2Var3.x0)) {
                final byte b13 = 1;
                qh7.s1(za2Var3.currentAccount).G0().a(-za2Var3.x0.id, new mkc(za2Var3) { // from class: ra2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = za2Var3;
                    }

                    @Override // mkc
                    public final void a(Object obj) {
                        byte b132 = b13;
                        za2 za2Var4 = this.b;
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                        switch (b132) {
                            case 0:
                                if (tL_premium_boostsStatus != null) {
                                    za2Var4.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < za2Var4.getMessagesController().n4.f2.f() ? R.drawable.permission_locked : 0);
                                    break;
                                }
                                break;
                            default:
                                za2Var4.M0 = tL_premium_boostsStatus;
                                break;
                        }
                    }
                });
                Context context4 = context3;
                za2Var = this;
                z98 z98Var2 = new z98(za2Var3.currentAccount, -za2Var3.x0.id, getResourceProvider(), context4);
                za2Var.M = z98Var2;
                qwb.Q(z98Var2, svb.M0(true), qwb.M(i), qwb.M(svb.i6));
                za2Var.G.addView(za2Var.M, n0f.o(-1, -2));
                final byte b14 = 20;
                za2Var.M.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = za2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b14;
                        byte b62 = 4;
                        sr5 sr5Var = null;
                        za2 za2Var4 = this.b;
                        switch (b52) {
                            case 0:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", za2Var4.w0);
                                bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                wh2 wh2Var = new wh2(bundle);
                                wh2Var.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var);
                                break;
                            case 1:
                                wa2 wa2Var = za2Var4.R0;
                                long j32 = za2Var4.C0;
                                if (!za2Var4.s.g()) {
                                    TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                    if (X1 == null) {
                                        TLRPC.Chat M0 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                        TLRPC.ChatPhoto chatPhoto = M0.photo;
                                        if (chatPhoto != null && chatPhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
                                            int i112 = chatPhoto2.dc_id;
                                            if (i112 != 0) {
                                                chatPhoto2.photo_big.dc_id = i112;
                                            }
                                            TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                            if (chatFull4 != null) {
                                                TLRPC.Photo photo = chatFull4.chat_photo;
                                                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                    sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                }
                                            }
                                            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    } else {
                                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                        if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                            PhotoViewer.r0().T1(null, za2Var4, null);
                                            TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                            int i122 = userProfilePhoto2.dc_id;
                                            if (i122 != 0) {
                                                userProfilePhoto2.photo_big.dc_id = i122;
                                            }
                                            PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 2:
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("chat_id", za2Var4.w0);
                                bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                wh2 wh2Var2 = new wh2(bundle2);
                                wh2Var2.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var2);
                                break;
                            case 3:
                                za2Var4.presentFragment(new uv0(za2Var4.w0));
                                break;
                            case 4:
                                za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                break;
                            case 5:
                                za2Var4.presentFragment(new dh1(za2Var4.x0));
                                break;
                            case 6:
                                za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                break;
                            case 7:
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("bot_id", za2Var4.C0);
                                za2Var4.presentFragment(new cg1(bundle3));
                                break;
                            case 8:
                                za2Var4.presentFragment(new ec(za2Var4.C0));
                                break;
                            case 9:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                break;
                            case 10:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                break;
                            case 11:
                                q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                break;
                            case 12:
                                za2Var4.n0();
                                break;
                            case 13:
                                za2Var4.i0();
                                break;
                            case 14:
                                za2 za2Var5 = this.b;
                                xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                break;
                            case 15:
                                if (ul.J1(za2Var4)) {
                                    lh6 lh6Var = new lh6(4);
                                    lh6Var.m0 = -za2Var4.w0;
                                    TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                    if (chatFull5 != null) {
                                        TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                        if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                            lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                        }
                                    }
                                    lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                    za2Var4.presentFragment(lh6Var);
                                    break;
                                }
                                break;
                            case 16:
                                long j42 = za2Var4.w0;
                                ksb ksbVar72 = za2Var4.I;
                                boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                ob2 ob2Var = new ob2(null);
                                ob2Var.N = new ArrayList();
                                ob2Var.O = new ArrayList();
                                ob2Var.Q = new ArrayList();
                                ob2Var.d0 = true;
                                ob2Var.g0 = new ArrayList();
                                ob2Var.p0 = new HashMap();
                                ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                ob2Var.t0 = false;
                                ob2Var.a0 = j42;
                                ob2Var.o0 = z62;
                                TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                ob2Var.Z = chatFull6;
                                if (chatFull6 != null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                    if (tL_chatInviteExported != null) {
                                        ob2Var.m0 = tL_chatInviteExported;
                                    } else {
                                        ob2Var.d0(false);
                                    }
                                }
                                za2Var4.presentFragment(ob2Var);
                                break;
                            case 17:
                                long j5 = za2Var4.w0;
                                hc2 hc2Var = new hc2(null);
                                hc2Var.w = new ArrayList();
                                hc2Var.P = false;
                                hc2Var.Q = false;
                                hc2Var.F = j5;
                                TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                hc2Var.f = M02;
                                hc2Var.s = se2.T(M02) && !hc2Var.f.megagroup;
                                hc2Var.h = za2Var4.y0;
                                za2Var4.presentFragment(hc2Var);
                                break;
                            case 18:
                                eq8 eq8Var = new eq8(za2Var4.w0);
                                eq8Var.s = new ta2(za2Var4, b62);
                                za2Var4.presentFragment(eq8Var);
                                break;
                            case 19:
                                za2Var4.f0();
                                break;
                            case 20:
                                mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                mg5Var.c = za2Var4.M0;
                                mg5Var.m0 = za2Var4;
                                za2Var4.presentFragment(mg5Var);
                                break;
                            case 21:
                                Bundle bundle4 = new Bundle();
                                bundle4.putLong("chat_id", za2Var4.w0);
                                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                wh2 wh2Var3 = new wh2(bundle4);
                                wh2Var3.B0(za2Var4.y0);
                                za2Var4.presentFragment(wh2Var3);
                                break;
                            case 22:
                                to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                to6Var.m0(chatFull7, chatFull7.exported_invite);
                                za2Var4.presentFragment(to6Var);
                                break;
                            case 23:
                                if (!se2.V(za2Var4.x0)) {
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putLong("chat_id", za2Var4.w0);
                                    ze2 ze2Var = new ze2(bundle5);
                                    TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                    ze2Var.b = chatFull8;
                                    if (chatFull8 != null) {
                                        if (ze2Var.a == null) {
                                            ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                        }
                                        ze2Var.d = new ArrayList();
                                        TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                        if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                            ze2Var.w = (byte) 0;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                            ze2Var.w = (byte) 2;
                                        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                            while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                    ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                }
                                                r9++;
                                            }
                                            ze2Var.w = (byte) 1;
                                        }
                                    }
                                    za2Var4.presentFragment(ze2Var);
                                    break;
                                } else {
                                    za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                    break;
                                }
                            default:
                                Bundle j6 = ez6.j(9, "chatMode");
                                j6.putLong("chat_id", za2Var4.w0);
                                j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                za2Var4.presentFragment(new gw1(j6));
                                break;
                        }
                    }
                });
            } else {
                za2Var = za2Var3;
            }
            if (za2Var.J0 || !za2Var.x0.creator) {
                context2 = context;
            } else {
                ksb ksbVar13 = new ksb(23, null, context, false, true);
                context2 = context;
                za2Var.R = ksbVar13;
                qwb.Q(ksbVar13, svb.M0(true), qwb.M(i), qwb.M(svb.i6));
                za2Var.R.n(R.drawable.msg_topics, fg6.L0(2131752240), za2Var.F0);
                za2Var.R.getCheckBox().setIcon(za2Var.G0 ? 0 : R.drawable.permission_locked);
                za2Var.G.addView(za2Var.R, n0f.c(-2.0f, -1));
                za2Var.R.setOnClickListener(new xc1((Object) za2Var, (Object) frameLayout, (byte) 16));
            }
            za2Var.t0();
        } else {
            za2Var = this;
            i = i10;
            charSequence = "";
            mz0Var = mz0Var2;
            i2 = 12;
            context2 = context;
        }
        za2Var.simpleActionBar.D();
        if (za2Var.D0 == null && !se2.d(za2Var.x0) && za2Var.O == null) {
            mwbVar = null;
        } else {
            mwbVar = null;
            za2Var.a = za2Var.simpleActionBar.C(1, fg6.L0(2131745619), null, null);
        }
        if (za2Var.I == null && za2Var.O == null && za2Var.J == null && za2Var.K == null && za2Var.R == null) {
            i3 = -2;
            i4 = -1;
        } else {
            atb atbVar = new atb(i2, za2Var.resourceProvider, context2);
            za2Var.Q = atbVar;
            if (za2Var.R != null) {
                atbVar.setText(fg6.L0(2131750541));
            } else {
                atbVar.setFixedSize(i2);
            }
            i3 = -2;
            i4 = -1;
            u1Var.addView(za2Var.Q, n0f.o(-1, -2));
        }
        LinearLayout linearLayout6 = new LinearLayout(context2);
        za2Var.S = linearLayout6;
        linearLayout6.setOrientation(1);
        u1Var.addView(za2Var.S, n0f.o(i4, i3));
        final byte b15 = 8;
        if (za2Var.x0 != null) {
            ksb ksbVar14 = new ksb(context2);
            za2Var.Y = ksbVar14;
            kg0 M0 = svb.M0(false);
            int i13 = svb.i6;
            qwb.Q(ksbVar14, M0, mwbVar, qwb.M(i13));
            ksb ksbVar15 = za2Var.Y;
            if (!se2.T(za2Var.x0)) {
                TLRPC.Chat chat3 = za2Var.x0;
                if (!chat3.creator && (!se2.N(chat3) || !se2.d(za2Var.x0))) {
                    i6 = 8;
                    ksbVar15.setVisibility(i6);
                    final byte b16 = 21;
                    za2Var.Y.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                        public final /* synthetic */ za2 b;

                        {
                            this.b = za2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b16;
                            byte b62 = 4;
                            sr5 sr5Var = null;
                            za2 za2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", za2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    wh2 wh2Var = new wh2(bundle);
                                    wh2Var.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var);
                                    break;
                                case 1:
                                    wa2 wa2Var = za2Var4.R0;
                                    long j32 = za2Var4.C0;
                                    if (!za2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", za2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    wh2 wh2Var2 = new wh2(bundle2);
                                    wh2Var2.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var2);
                                    break;
                                case 3:
                                    za2Var4.presentFragment(new uv0(za2Var4.w0));
                                    break;
                                case 4:
                                    za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                    break;
                                case 5:
                                    za2Var4.presentFragment(new dh1(za2Var4.x0));
                                    break;
                                case 6:
                                    za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", za2Var4.C0);
                                    za2Var4.presentFragment(new cg1(bundle3));
                                    break;
                                case 8:
                                    za2Var4.presentFragment(new ec(za2Var4.C0));
                                    break;
                                case 9:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                    break;
                                case 12:
                                    za2Var4.n0();
                                    break;
                                case 13:
                                    za2Var4.i0();
                                    break;
                                case 14:
                                    za2 za2Var5 = this.b;
                                    xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ul.J1(za2Var4)) {
                                        lh6 lh6Var = new lh6(4);
                                        lh6Var.m0 = -za2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                        za2Var4.presentFragment(lh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = za2Var4.w0;
                                    ksb ksbVar72 = za2Var4.I;
                                    boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                    ob2 ob2Var = new ob2(null);
                                    ob2Var.N = new ArrayList();
                                    ob2Var.O = new ArrayList();
                                    ob2Var.Q = new ArrayList();
                                    ob2Var.d0 = true;
                                    ob2Var.g0 = new ArrayList();
                                    ob2Var.p0 = new HashMap();
                                    ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                    ob2Var.t0 = false;
                                    ob2Var.a0 = j42;
                                    ob2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                    ob2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ob2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ob2Var.d0(false);
                                        }
                                    }
                                    za2Var4.presentFragment(ob2Var);
                                    break;
                                case 17:
                                    long j5 = za2Var4.w0;
                                    hc2 hc2Var = new hc2(null);
                                    hc2Var.w = new ArrayList();
                                    hc2Var.P = false;
                                    hc2Var.Q = false;
                                    hc2Var.F = j5;
                                    TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    hc2Var.f = M022;
                                    hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                    hc2Var.h = za2Var4.y0;
                                    za2Var4.presentFragment(hc2Var);
                                    break;
                                case 18:
                                    eq8 eq8Var = new eq8(za2Var4.w0);
                                    eq8Var.s = new ta2(za2Var4, b62);
                                    za2Var4.presentFragment(eq8Var);
                                    break;
                                case 19:
                                    za2Var4.f0();
                                    break;
                                case 20:
                                    mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                    mg5Var.c = za2Var4.M0;
                                    mg5Var.m0 = za2Var4;
                                    za2Var4.presentFragment(mg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", za2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                    wh2 wh2Var3 = new wh2(bundle4);
                                    wh2Var3.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var3);
                                    break;
                                case 22:
                                    to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                    to6Var.m0(chatFull7, chatFull7.exported_invite);
                                    za2Var4.presentFragment(to6Var);
                                    break;
                                case 23:
                                    if (!se2.V(za2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", za2Var4.w0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                        ze2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ze2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ze2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        za2Var4.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ez6.j(9, "chatMode");
                                    j6.putLong("chat_id", za2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                    za2Var4.presentFragment(new gw1(j6));
                                    break;
                            }
                        }
                    });
                    ksb ksbVar16 = new ksb(context2);
                    za2Var.W = ksbVar16;
                    qwb.Q(ksbVar16, svb.M0(false), mwbVar, qwb.M(i13));
                    final byte b17 = 22;
                    za2Var.W.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                        public final /* synthetic */ za2 b;

                        {
                            this.b = za2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b17;
                            byte b62 = 4;
                            sr5 sr5Var = null;
                            za2 za2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", za2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    wh2 wh2Var = new wh2(bundle);
                                    wh2Var.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var);
                                    break;
                                case 1:
                                    wa2 wa2Var = za2Var4.R0;
                                    long j32 = za2Var4.C0;
                                    if (!za2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", za2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    wh2 wh2Var2 = new wh2(bundle2);
                                    wh2Var2.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var2);
                                    break;
                                case 3:
                                    za2Var4.presentFragment(new uv0(za2Var4.w0));
                                    break;
                                case 4:
                                    za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                    break;
                                case 5:
                                    za2Var4.presentFragment(new dh1(za2Var4.x0));
                                    break;
                                case 6:
                                    za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", za2Var4.C0);
                                    za2Var4.presentFragment(new cg1(bundle3));
                                    break;
                                case 8:
                                    za2Var4.presentFragment(new ec(za2Var4.C0));
                                    break;
                                case 9:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                    break;
                                case 12:
                                    za2Var4.n0();
                                    break;
                                case 13:
                                    za2Var4.i0();
                                    break;
                                case 14:
                                    za2 za2Var5 = this.b;
                                    xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ul.J1(za2Var4)) {
                                        lh6 lh6Var = new lh6(4);
                                        lh6Var.m0 = -za2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                        za2Var4.presentFragment(lh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = za2Var4.w0;
                                    ksb ksbVar72 = za2Var4.I;
                                    boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                    ob2 ob2Var = new ob2(null);
                                    ob2Var.N = new ArrayList();
                                    ob2Var.O = new ArrayList();
                                    ob2Var.Q = new ArrayList();
                                    ob2Var.d0 = true;
                                    ob2Var.g0 = new ArrayList();
                                    ob2Var.p0 = new HashMap();
                                    ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                    ob2Var.t0 = false;
                                    ob2Var.a0 = j42;
                                    ob2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                    ob2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ob2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ob2Var.d0(false);
                                        }
                                    }
                                    za2Var4.presentFragment(ob2Var);
                                    break;
                                case 17:
                                    long j5 = za2Var4.w0;
                                    hc2 hc2Var = new hc2(null);
                                    hc2Var.w = new ArrayList();
                                    hc2Var.P = false;
                                    hc2Var.Q = false;
                                    hc2Var.F = j5;
                                    TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    hc2Var.f = M022;
                                    hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                    hc2Var.h = za2Var4.y0;
                                    za2Var4.presentFragment(hc2Var);
                                    break;
                                case 18:
                                    eq8 eq8Var = new eq8(za2Var4.w0);
                                    eq8Var.s = new ta2(za2Var4, b62);
                                    za2Var4.presentFragment(eq8Var);
                                    break;
                                case 19:
                                    za2Var4.f0();
                                    break;
                                case 20:
                                    mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                    mg5Var.c = za2Var4.M0;
                                    mg5Var.m0 = za2Var4;
                                    za2Var4.presentFragment(mg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", za2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                    wh2 wh2Var3 = new wh2(bundle4);
                                    wh2Var3.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var3);
                                    break;
                                case 22:
                                    to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                    to6Var.m0(chatFull7, chatFull7.exported_invite);
                                    za2Var4.presentFragment(to6Var);
                                    break;
                                case 23:
                                    if (!se2.V(za2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", za2Var4.w0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                        ze2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ze2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ze2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        za2Var4.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ez6.j(9, "chatMode");
                                    j6.putLong("chat_id", za2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                    za2Var4.presentFragment(new gw1(j6));
                                    break;
                            }
                        }
                    });
                    ksb ksbVar17 = new ksb(context2);
                    za2Var.P = ksbVar17;
                    qwb.Q(ksbVar17, svb.M0(false), mwbVar, qwb.M(i13));
                    final byte b18 = 23;
                    za2Var.P.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                        public final /* synthetic */ za2 b;

                        {
                            this.b = za2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b18;
                            byte b62 = 4;
                            sr5 sr5Var = null;
                            za2 za2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", za2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    wh2 wh2Var = new wh2(bundle);
                                    wh2Var.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var);
                                    break;
                                case 1:
                                    wa2 wa2Var = za2Var4.R0;
                                    long j32 = za2Var4.C0;
                                    if (!za2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", za2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    wh2 wh2Var2 = new wh2(bundle2);
                                    wh2Var2.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var2);
                                    break;
                                case 3:
                                    za2Var4.presentFragment(new uv0(za2Var4.w0));
                                    break;
                                case 4:
                                    za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                    break;
                                case 5:
                                    za2Var4.presentFragment(new dh1(za2Var4.x0));
                                    break;
                                case 6:
                                    za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", za2Var4.C0);
                                    za2Var4.presentFragment(new cg1(bundle3));
                                    break;
                                case 8:
                                    za2Var4.presentFragment(new ec(za2Var4.C0));
                                    break;
                                case 9:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                    break;
                                case 12:
                                    za2Var4.n0();
                                    break;
                                case 13:
                                    za2Var4.i0();
                                    break;
                                case 14:
                                    za2 za2Var5 = this.b;
                                    xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ul.J1(za2Var4)) {
                                        lh6 lh6Var = new lh6(4);
                                        lh6Var.m0 = -za2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                        za2Var4.presentFragment(lh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = za2Var4.w0;
                                    ksb ksbVar72 = za2Var4.I;
                                    boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                    ob2 ob2Var = new ob2(null);
                                    ob2Var.N = new ArrayList();
                                    ob2Var.O = new ArrayList();
                                    ob2Var.Q = new ArrayList();
                                    ob2Var.d0 = true;
                                    ob2Var.g0 = new ArrayList();
                                    ob2Var.p0 = new HashMap();
                                    ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                    ob2Var.t0 = false;
                                    ob2Var.a0 = j42;
                                    ob2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                    ob2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ob2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ob2Var.d0(false);
                                        }
                                    }
                                    za2Var4.presentFragment(ob2Var);
                                    break;
                                case 17:
                                    long j5 = za2Var4.w0;
                                    hc2 hc2Var = new hc2(null);
                                    hc2Var.w = new ArrayList();
                                    hc2Var.P = false;
                                    hc2Var.Q = false;
                                    hc2Var.F = j5;
                                    TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    hc2Var.f = M022;
                                    hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                    hc2Var.h = za2Var4.y0;
                                    za2Var4.presentFragment(hc2Var);
                                    break;
                                case 18:
                                    eq8 eq8Var = new eq8(za2Var4.w0);
                                    eq8Var.s = new ta2(za2Var4, b62);
                                    za2Var4.presentFragment(eq8Var);
                                    break;
                                case 19:
                                    za2Var4.f0();
                                    break;
                                case 20:
                                    mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                    mg5Var.c = za2Var4.M0;
                                    mg5Var.m0 = za2Var4;
                                    za2Var4.presentFragment(mg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", za2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                    wh2 wh2Var3 = new wh2(bundle4);
                                    wh2Var3.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var3);
                                    break;
                                case 22:
                                    to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                    to6Var.m0(chatFull7, chatFull7.exported_invite);
                                    za2Var4.presentFragment(to6Var);
                                    break;
                                case 23:
                                    if (!se2.V(za2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", za2Var4.w0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                        ze2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ze2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ze2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        za2Var4.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ez6.j(9, "chatMode");
                                    j6.putLong("chat_id", za2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                    za2Var4.presentFragment(new gw1(j6));
                                    break;
                            }
                        }
                    });
                    if (se2.y(28, za2Var.x0)) {
                        ksb ksbVar18 = new ksb(context2);
                        za2Var.f0 = ksbVar18;
                        qwb.Q(ksbVar18, svb.M0(false), mwbVar, qwb.M(i13));
                        final byte b19 = 24;
                        za2Var.f0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                            public final /* synthetic */ za2 b;

                            {
                                this.b = za2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b19;
                                byte b62 = 4;
                                sr5 sr5Var = null;
                                za2 za2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", za2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        wh2 wh2Var = new wh2(bundle);
                                        wh2Var.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var);
                                        break;
                                    case 1:
                                        wa2 wa2Var = za2Var4.R0;
                                        long j32 = za2Var4.C0;
                                        if (!za2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", za2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        wh2 wh2Var2 = new wh2(bundle2);
                                        wh2Var2.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var2);
                                        break;
                                    case 3:
                                        za2Var4.presentFragment(new uv0(za2Var4.w0));
                                        break;
                                    case 4:
                                        za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                        break;
                                    case 5:
                                        za2Var4.presentFragment(new dh1(za2Var4.x0));
                                        break;
                                    case 6:
                                        za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", za2Var4.C0);
                                        za2Var4.presentFragment(new cg1(bundle3));
                                        break;
                                    case 8:
                                        za2Var4.presentFragment(new ec(za2Var4.C0));
                                        break;
                                    case 9:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                        break;
                                    case 12:
                                        za2Var4.n0();
                                        break;
                                    case 13:
                                        za2Var4.i0();
                                        break;
                                    case 14:
                                        za2 za2Var5 = this.b;
                                        xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ul.J1(za2Var4)) {
                                            lh6 lh6Var = new lh6(4);
                                            lh6Var.m0 = -za2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                            za2Var4.presentFragment(lh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = za2Var4.w0;
                                        ksb ksbVar72 = za2Var4.I;
                                        boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                        ob2 ob2Var = new ob2(null);
                                        ob2Var.N = new ArrayList();
                                        ob2Var.O = new ArrayList();
                                        ob2Var.Q = new ArrayList();
                                        ob2Var.d0 = true;
                                        ob2Var.g0 = new ArrayList();
                                        ob2Var.p0 = new HashMap();
                                        ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                        ob2Var.t0 = false;
                                        ob2Var.a0 = j42;
                                        ob2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                        ob2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ob2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ob2Var.d0(false);
                                            }
                                        }
                                        za2Var4.presentFragment(ob2Var);
                                        break;
                                    case 17:
                                        long j5 = za2Var4.w0;
                                        hc2 hc2Var = new hc2(null);
                                        hc2Var.w = new ArrayList();
                                        hc2Var.P = false;
                                        hc2Var.Q = false;
                                        hc2Var.F = j5;
                                        TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        hc2Var.f = M022;
                                        hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                        hc2Var.h = za2Var4.y0;
                                        za2Var4.presentFragment(hc2Var);
                                        break;
                                    case 18:
                                        eq8 eq8Var = new eq8(za2Var4.w0);
                                        eq8Var.s = new ta2(za2Var4, b62);
                                        za2Var4.presentFragment(eq8Var);
                                        break;
                                    case 19:
                                        za2Var4.f0();
                                        break;
                                    case 20:
                                        mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                        mg5Var.c = za2Var4.M0;
                                        mg5Var.m0 = za2Var4;
                                        za2Var4.presentFragment(mg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", za2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                        wh2 wh2Var3 = new wh2(bundle4);
                                        wh2Var3.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var3);
                                        break;
                                    case 22:
                                        to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                        to6Var.m0(chatFull7, chatFull7.exported_invite);
                                        za2Var4.presentFragment(to6Var);
                                        break;
                                    case 23:
                                        if (!se2.V(za2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", za2Var4.w0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                            ze2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            za2Var4.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ez6.j(9, "chatMode");
                                        j6.putLong("chat_id", za2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                        za2Var4.presentFragment(new gw1(j6));
                                        break;
                                }
                            }
                        });
                        za2Var.d0();
                    }
                    ksb ksbVar19 = new ksb(context2);
                    za2Var.X = ksbVar19;
                    final byte b20 = 0;
                    qwb.Q(ksbVar19, svb.M0(false), mwbVar, qwb.M(i13));
                    za2Var.X.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                        public final /* synthetic */ za2 b;

                        {
                            this.b = za2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b20;
                            byte b62 = 4;
                            sr5 sr5Var = null;
                            za2 za2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", za2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    wh2 wh2Var = new wh2(bundle);
                                    wh2Var.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var);
                                    break;
                                case 1:
                                    wa2 wa2Var = za2Var4.R0;
                                    long j32 = za2Var4.C0;
                                    if (!za2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", za2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    wh2 wh2Var2 = new wh2(bundle2);
                                    wh2Var2.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var2);
                                    break;
                                case 3:
                                    za2Var4.presentFragment(new uv0(za2Var4.w0));
                                    break;
                                case 4:
                                    za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                    break;
                                case 5:
                                    za2Var4.presentFragment(new dh1(za2Var4.x0));
                                    break;
                                case 6:
                                    za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", za2Var4.C0);
                                    za2Var4.presentFragment(new cg1(bundle3));
                                    break;
                                case 8:
                                    za2Var4.presentFragment(new ec(za2Var4.C0));
                                    break;
                                case 9:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                    break;
                                case 12:
                                    za2Var4.n0();
                                    break;
                                case 13:
                                    za2Var4.i0();
                                    break;
                                case 14:
                                    za2 za2Var5 = this.b;
                                    xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ul.J1(za2Var4)) {
                                        lh6 lh6Var = new lh6(4);
                                        lh6Var.m0 = -za2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                        za2Var4.presentFragment(lh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = za2Var4.w0;
                                    ksb ksbVar72 = za2Var4.I;
                                    boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                    ob2 ob2Var = new ob2(null);
                                    ob2Var.N = new ArrayList();
                                    ob2Var.O = new ArrayList();
                                    ob2Var.Q = new ArrayList();
                                    ob2Var.d0 = true;
                                    ob2Var.g0 = new ArrayList();
                                    ob2Var.p0 = new HashMap();
                                    ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                    ob2Var.t0 = false;
                                    ob2Var.a0 = j42;
                                    ob2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                    ob2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ob2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ob2Var.d0(false);
                                        }
                                    }
                                    za2Var4.presentFragment(ob2Var);
                                    break;
                                case 17:
                                    long j5 = za2Var4.w0;
                                    hc2 hc2Var = new hc2(null);
                                    hc2Var.w = new ArrayList();
                                    hc2Var.P = false;
                                    hc2Var.Q = false;
                                    hc2Var.F = j5;
                                    TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    hc2Var.f = M022;
                                    hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                    hc2Var.h = za2Var4.y0;
                                    za2Var4.presentFragment(hc2Var);
                                    break;
                                case 18:
                                    eq8 eq8Var = new eq8(za2Var4.w0);
                                    eq8Var.s = new ta2(za2Var4, b62);
                                    za2Var4.presentFragment(eq8Var);
                                    break;
                                case 19:
                                    za2Var4.f0();
                                    break;
                                case 20:
                                    mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                    mg5Var.c = za2Var4.M0;
                                    mg5Var.m0 = za2Var4;
                                    za2Var4.presentFragment(mg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", za2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                    wh2 wh2Var3 = new wh2(bundle4);
                                    wh2Var3.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var3);
                                    break;
                                case 22:
                                    to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                    to6Var.m0(chatFull7, chatFull7.exported_invite);
                                    za2Var4.presentFragment(to6Var);
                                    break;
                                case 23:
                                    if (!se2.V(za2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", za2Var4.w0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                        ze2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ze2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ze2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        za2Var4.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ez6.j(9, "chatMode");
                                    j6.putLong("chat_id", za2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                    za2Var4.presentFragment(new gw1(j6));
                                    break;
                            }
                        }
                    });
                    ksb ksbVar20 = new ksb(context2);
                    za2Var.U = ksbVar20;
                    qwb.Q(ksbVar20, svb.M0(false), mwbVar, qwb.M(i13));
                    final byte b21 = 2;
                    za2Var.U.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                        public final /* synthetic */ za2 b;

                        {
                            this.b = za2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b21;
                            byte b62 = 4;
                            sr5 sr5Var = null;
                            za2 za2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", za2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    wh2 wh2Var = new wh2(bundle);
                                    wh2Var.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var);
                                    break;
                                case 1:
                                    wa2 wa2Var = za2Var4.R0;
                                    long j32 = za2Var4.C0;
                                    if (!za2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", za2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    wh2 wh2Var2 = new wh2(bundle2);
                                    wh2Var2.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var2);
                                    break;
                                case 3:
                                    za2Var4.presentFragment(new uv0(za2Var4.w0));
                                    break;
                                case 4:
                                    za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                    break;
                                case 5:
                                    za2Var4.presentFragment(new dh1(za2Var4.x0));
                                    break;
                                case 6:
                                    za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", za2Var4.C0);
                                    za2Var4.presentFragment(new cg1(bundle3));
                                    break;
                                case 8:
                                    za2Var4.presentFragment(new ec(za2Var4.C0));
                                    break;
                                case 9:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                    break;
                                case 12:
                                    za2Var4.n0();
                                    break;
                                case 13:
                                    za2Var4.i0();
                                    break;
                                case 14:
                                    za2 za2Var5 = this.b;
                                    xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ul.J1(za2Var4)) {
                                        lh6 lh6Var = new lh6(4);
                                        lh6Var.m0 = -za2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                        za2Var4.presentFragment(lh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = za2Var4.w0;
                                    ksb ksbVar72 = za2Var4.I;
                                    boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                    ob2 ob2Var = new ob2(null);
                                    ob2Var.N = new ArrayList();
                                    ob2Var.O = new ArrayList();
                                    ob2Var.Q = new ArrayList();
                                    ob2Var.d0 = true;
                                    ob2Var.g0 = new ArrayList();
                                    ob2Var.p0 = new HashMap();
                                    ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                    ob2Var.t0 = false;
                                    ob2Var.a0 = j42;
                                    ob2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                    ob2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ob2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ob2Var.d0(false);
                                        }
                                    }
                                    za2Var4.presentFragment(ob2Var);
                                    break;
                                case 17:
                                    long j5 = za2Var4.w0;
                                    hc2 hc2Var = new hc2(null);
                                    hc2Var.w = new ArrayList();
                                    hc2Var.P = false;
                                    hc2Var.Q = false;
                                    hc2Var.F = j5;
                                    TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    hc2Var.f = M022;
                                    hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                    hc2Var.h = za2Var4.y0;
                                    za2Var4.presentFragment(hc2Var);
                                    break;
                                case 18:
                                    eq8 eq8Var = new eq8(za2Var4.w0);
                                    eq8Var.s = new ta2(za2Var4, b62);
                                    za2Var4.presentFragment(eq8Var);
                                    break;
                                case 19:
                                    za2Var4.f0();
                                    break;
                                case 20:
                                    mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                    mg5Var.c = za2Var4.M0;
                                    mg5Var.m0 = za2Var4;
                                    za2Var4.presentFragment(mg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", za2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                    wh2 wh2Var3 = new wh2(bundle4);
                                    wh2Var3.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var3);
                                    break;
                                case 22:
                                    to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                    to6Var.m0(chatFull7, chatFull7.exported_invite);
                                    za2Var4.presentFragment(to6Var);
                                    break;
                                case 23:
                                    if (!se2.V(za2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", za2Var4.w0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                        ze2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ze2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ze2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        za2Var4.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ez6.j(9, "chatMode");
                                    j6.putLong("chat_id", za2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                    za2Var4.presentFragment(new gw1(j6));
                                    break;
                            }
                        }
                    });
                    if (!se2.V(za2Var.x0)) {
                        ksb ksbVar21 = new ksb(context2);
                        za2Var.V = ksbVar21;
                        qwb.Q(ksbVar21, svb.M0(false), mwbVar, qwb.M(i13));
                        final byte b22 = 3;
                        za2Var.V.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                            public final /* synthetic */ za2 b;

                            {
                                this.b = za2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b22;
                                byte b62 = 4;
                                sr5 sr5Var = null;
                                za2 za2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", za2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        wh2 wh2Var = new wh2(bundle);
                                        wh2Var.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var);
                                        break;
                                    case 1:
                                        wa2 wa2Var = za2Var4.R0;
                                        long j32 = za2Var4.C0;
                                        if (!za2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", za2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        wh2 wh2Var2 = new wh2(bundle2);
                                        wh2Var2.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var2);
                                        break;
                                    case 3:
                                        za2Var4.presentFragment(new uv0(za2Var4.w0));
                                        break;
                                    case 4:
                                        za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                        break;
                                    case 5:
                                        za2Var4.presentFragment(new dh1(za2Var4.x0));
                                        break;
                                    case 6:
                                        za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", za2Var4.C0);
                                        za2Var4.presentFragment(new cg1(bundle3));
                                        break;
                                    case 8:
                                        za2Var4.presentFragment(new ec(za2Var4.C0));
                                        break;
                                    case 9:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                        break;
                                    case 12:
                                        za2Var4.n0();
                                        break;
                                    case 13:
                                        za2Var4.i0();
                                        break;
                                    case 14:
                                        za2 za2Var5 = this.b;
                                        xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ul.J1(za2Var4)) {
                                            lh6 lh6Var = new lh6(4);
                                            lh6Var.m0 = -za2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                            za2Var4.presentFragment(lh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = za2Var4.w0;
                                        ksb ksbVar72 = za2Var4.I;
                                        boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                        ob2 ob2Var = new ob2(null);
                                        ob2Var.N = new ArrayList();
                                        ob2Var.O = new ArrayList();
                                        ob2Var.Q = new ArrayList();
                                        ob2Var.d0 = true;
                                        ob2Var.g0 = new ArrayList();
                                        ob2Var.p0 = new HashMap();
                                        ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                        ob2Var.t0 = false;
                                        ob2Var.a0 = j42;
                                        ob2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                        ob2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ob2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ob2Var.d0(false);
                                            }
                                        }
                                        za2Var4.presentFragment(ob2Var);
                                        break;
                                    case 17:
                                        long j5 = za2Var4.w0;
                                        hc2 hc2Var = new hc2(null);
                                        hc2Var.w = new ArrayList();
                                        hc2Var.P = false;
                                        hc2Var.Q = false;
                                        hc2Var.F = j5;
                                        TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        hc2Var.f = M022;
                                        hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                        hc2Var.h = za2Var4.y0;
                                        za2Var4.presentFragment(hc2Var);
                                        break;
                                    case 18:
                                        eq8 eq8Var = new eq8(za2Var4.w0);
                                        eq8Var.s = new ta2(za2Var4, b62);
                                        za2Var4.presentFragment(eq8Var);
                                        break;
                                    case 19:
                                        za2Var4.f0();
                                        break;
                                    case 20:
                                        mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                        mg5Var.c = za2Var4.M0;
                                        mg5Var.m0 = za2Var4;
                                        za2Var4.presentFragment(mg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", za2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                        wh2 wh2Var3 = new wh2(bundle4);
                                        wh2Var3.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var3);
                                        break;
                                    case 22:
                                        to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                        to6Var.m0(chatFull7, chatFull7.exported_invite);
                                        za2Var4.presentFragment(to6Var);
                                        break;
                                    case 23:
                                        if (!se2.V(za2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", za2Var4.w0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                            ze2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            za2Var4.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ez6.j(9, "chatMode");
                                        j6.putLong("chat_id", za2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                        za2Var4.presentFragment(new gw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    ksb ksbVar22 = new ksb(context2);
                    za2Var.a0 = ksbVar22;
                    ksbVar22.o(R.drawable.menu_feature_premium, b0(fg6.L0(2131752439)), false);
                    qwb.Q(za2Var.a0, svb.M0(false), mwbVar, qwb.M(i13));
                    final byte b23 = 4;
                    za2Var.a0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                        public final /* synthetic */ za2 b;

                        {
                            this.b = za2Var;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b52 = b23;
                            byte b62 = 4;
                            sr5 sr5Var = null;
                            za2 za2Var4 = this.b;
                            switch (b52) {
                                case 0:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("chat_id", za2Var4.w0);
                                    bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                    wh2 wh2Var = new wh2(bundle);
                                    wh2Var.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var);
                                    break;
                                case 1:
                                    wa2 wa2Var = za2Var4.R0;
                                    long j32 = za2Var4.C0;
                                    if (!za2Var4.s.g()) {
                                        TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                        if (X1 == null) {
                                            TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                            TLRPC.ChatPhoto chatPhoto = M02.photo;
                                            if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                int i112 = chatPhoto2.dc_id;
                                                if (i112 != 0) {
                                                    chatPhoto2.photo_big.dc_id = i112;
                                                }
                                                TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                if (chatFull4 != null) {
                                                    TLRPC.Photo photo = chatFull4.chat_photo;
                                                    if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                        sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                    }
                                                }
                                                PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        } else {
                                            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                            if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                PhotoViewer.r0().T1(null, za2Var4, null);
                                                TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                int i122 = userProfilePhoto2.dc_id;
                                                if (i122 != 0) {
                                                    userProfilePhoto2.photo_big.dc_id = i122;
                                                }
                                                PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 2:
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", za2Var4.w0);
                                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                    wh2 wh2Var2 = new wh2(bundle2);
                                    wh2Var2.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var2);
                                    break;
                                case 3:
                                    za2Var4.presentFragment(new uv0(za2Var4.w0));
                                    break;
                                case 4:
                                    za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                    break;
                                case 5:
                                    za2Var4.presentFragment(new dh1(za2Var4.x0));
                                    break;
                                case 6:
                                    za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                    break;
                                case 7:
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("bot_id", za2Var4.C0);
                                    za2Var4.presentFragment(new cg1(bundle3));
                                    break;
                                case 8:
                                    za2Var4.presentFragment(new ec(za2Var4.C0));
                                    break;
                                case 9:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                    break;
                                case 10:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                    break;
                                case 11:
                                    q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                    break;
                                case 12:
                                    za2Var4.n0();
                                    break;
                                case 13:
                                    za2Var4.i0();
                                    break;
                                case 14:
                                    za2 za2Var5 = this.b;
                                    xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                    break;
                                case 15:
                                    if (ul.J1(za2Var4)) {
                                        lh6 lh6Var = new lh6(4);
                                        lh6Var.m0 = -za2Var4.w0;
                                        TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                        if (chatFull5 != null) {
                                            TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                            if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                            }
                                        }
                                        lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                        za2Var4.presentFragment(lh6Var);
                                        break;
                                    }
                                    break;
                                case 16:
                                    long j42 = za2Var4.w0;
                                    ksb ksbVar72 = za2Var4.I;
                                    boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                    ob2 ob2Var = new ob2(null);
                                    ob2Var.N = new ArrayList();
                                    ob2Var.O = new ArrayList();
                                    ob2Var.Q = new ArrayList();
                                    ob2Var.d0 = true;
                                    ob2Var.g0 = new ArrayList();
                                    ob2Var.p0 = new HashMap();
                                    ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                    ob2Var.t0 = false;
                                    ob2Var.a0 = j42;
                                    ob2Var.o0 = z62;
                                    TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                    ob2Var.Z = chatFull6;
                                    if (chatFull6 != null) {
                                        TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                        if (tL_chatInviteExported != null) {
                                            ob2Var.m0 = tL_chatInviteExported;
                                        } else {
                                            ob2Var.d0(false);
                                        }
                                    }
                                    za2Var4.presentFragment(ob2Var);
                                    break;
                                case 17:
                                    long j5 = za2Var4.w0;
                                    hc2 hc2Var = new hc2(null);
                                    hc2Var.w = new ArrayList();
                                    hc2Var.P = false;
                                    hc2Var.Q = false;
                                    hc2Var.F = j5;
                                    TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                    hc2Var.f = M022;
                                    hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                    hc2Var.h = za2Var4.y0;
                                    za2Var4.presentFragment(hc2Var);
                                    break;
                                case 18:
                                    eq8 eq8Var = new eq8(za2Var4.w0);
                                    eq8Var.s = new ta2(za2Var4, b62);
                                    za2Var4.presentFragment(eq8Var);
                                    break;
                                case 19:
                                    za2Var4.f0();
                                    break;
                                case 20:
                                    mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                    mg5Var.c = za2Var4.M0;
                                    mg5Var.m0 = za2Var4;
                                    za2Var4.presentFragment(mg5Var);
                                    break;
                                case 21:
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putLong("chat_id", za2Var4.w0);
                                    bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                    wh2 wh2Var3 = new wh2(bundle4);
                                    wh2Var3.B0(za2Var4.y0);
                                    za2Var4.presentFragment(wh2Var3);
                                    break;
                                case 22:
                                    to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                    TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                    to6Var.m0(chatFull7, chatFull7.exported_invite);
                                    za2Var4.presentFragment(to6Var);
                                    break;
                                case 23:
                                    if (!se2.V(za2Var4.x0)) {
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("chat_id", za2Var4.w0);
                                        ze2 ze2Var = new ze2(bundle5);
                                        TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                        ze2Var.b = chatFull8;
                                        if (chatFull8 != null) {
                                            if (ze2Var.a == null) {
                                                ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                            }
                                            ze2Var.d = new ArrayList();
                                            TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                ze2Var.w = (byte) 0;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                ze2Var.w = (byte) 2;
                                            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                    if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                        ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                    }
                                                    r9++;
                                                }
                                                ze2Var.w = (byte) 1;
                                            }
                                        }
                                        za2Var4.presentFragment(ze2Var);
                                        break;
                                    } else {
                                        za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                        break;
                                    }
                                default:
                                    Bundle j6 = ez6.j(9, "chatMode");
                                    j6.putLong("chat_id", za2Var4.w0);
                                    j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                    za2Var4.presentFragment(new gw1(j6));
                                    break;
                            }
                        }
                    });
                    za2Var.a0.setVisibility(8);
                    if (!se2.T(za2Var.x0) || za2Var.x0.gigagroup) {
                        ksb ksbVar23 = new ksb(context2);
                        za2Var.Z = ksbVar23;
                        ksbVar23.o(R.drawable.msg_log, fg6.L0(2131751037), false);
                        qwb.Q(za2Var.Z, svb.M0(false), mwbVar, qwb.M(i13));
                        final byte b24 = 5;
                        za2Var.Z.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                            public final /* synthetic */ za2 b;

                            {
                                this.b = za2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b24;
                                byte b62 = 4;
                                sr5 sr5Var = null;
                                za2 za2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", za2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        wh2 wh2Var = new wh2(bundle);
                                        wh2Var.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var);
                                        break;
                                    case 1:
                                        wa2 wa2Var = za2Var4.R0;
                                        long j32 = za2Var4.C0;
                                        if (!za2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", za2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        wh2 wh2Var2 = new wh2(bundle2);
                                        wh2Var2.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var2);
                                        break;
                                    case 3:
                                        za2Var4.presentFragment(new uv0(za2Var4.w0));
                                        break;
                                    case 4:
                                        za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                        break;
                                    case 5:
                                        za2Var4.presentFragment(new dh1(za2Var4.x0));
                                        break;
                                    case 6:
                                        za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", za2Var4.C0);
                                        za2Var4.presentFragment(new cg1(bundle3));
                                        break;
                                    case 8:
                                        za2Var4.presentFragment(new ec(za2Var4.C0));
                                        break;
                                    case 9:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                        break;
                                    case 12:
                                        za2Var4.n0();
                                        break;
                                    case 13:
                                        za2Var4.i0();
                                        break;
                                    case 14:
                                        za2 za2Var5 = this.b;
                                        xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ul.J1(za2Var4)) {
                                            lh6 lh6Var = new lh6(4);
                                            lh6Var.m0 = -za2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                            za2Var4.presentFragment(lh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = za2Var4.w0;
                                        ksb ksbVar72 = za2Var4.I;
                                        boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                        ob2 ob2Var = new ob2(null);
                                        ob2Var.N = new ArrayList();
                                        ob2Var.O = new ArrayList();
                                        ob2Var.Q = new ArrayList();
                                        ob2Var.d0 = true;
                                        ob2Var.g0 = new ArrayList();
                                        ob2Var.p0 = new HashMap();
                                        ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                        ob2Var.t0 = false;
                                        ob2Var.a0 = j42;
                                        ob2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                        ob2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ob2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ob2Var.d0(false);
                                            }
                                        }
                                        za2Var4.presentFragment(ob2Var);
                                        break;
                                    case 17:
                                        long j5 = za2Var4.w0;
                                        hc2 hc2Var = new hc2(null);
                                        hc2Var.w = new ArrayList();
                                        hc2Var.P = false;
                                        hc2Var.Q = false;
                                        hc2Var.F = j5;
                                        TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        hc2Var.f = M022;
                                        hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                        hc2Var.h = za2Var4.y0;
                                        za2Var4.presentFragment(hc2Var);
                                        break;
                                    case 18:
                                        eq8 eq8Var = new eq8(za2Var4.w0);
                                        eq8Var.s = new ta2(za2Var4, b62);
                                        za2Var4.presentFragment(eq8Var);
                                        break;
                                    case 19:
                                        za2Var4.f0();
                                        break;
                                    case 20:
                                        mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                        mg5Var.c = za2Var4.M0;
                                        mg5Var.m0 = za2Var4;
                                        za2Var4.presentFragment(mg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", za2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                        wh2 wh2Var3 = new wh2(bundle4);
                                        wh2Var3.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var3);
                                        break;
                                    case 22:
                                        to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                        to6Var.m0(chatFull7, chatFull7.exported_invite);
                                        za2Var4.presentFragment(to6Var);
                                        break;
                                    case 23:
                                        if (!se2.V(za2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", za2Var4.w0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                            ze2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            za2Var4.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ez6.j(9, "chatMode");
                                        j6.putLong("chat_id", za2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                        za2Var4.presentFragment(new gw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    if (se2.R(za2Var.x0)) {
                        ksb ksbVar24 = new ksb(context2);
                        za2Var.b0 = ksbVar24;
                        ksbVar24.o(R.drawable.msg_stats, fg6.L0(2131744490), true);
                        qwb.Q(za2Var.b0, svb.M0(false), mwbVar, qwb.M(i13));
                        final byte b25 = 6;
                        za2Var.b0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                            public final /* synthetic */ za2 b;

                            {
                                this.b = za2Var;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b52 = b25;
                                byte b62 = 4;
                                sr5 sr5Var = null;
                                za2 za2Var4 = this.b;
                                switch (b52) {
                                    case 0:
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("chat_id", za2Var4.w0);
                                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                                        wh2 wh2Var = new wh2(bundle);
                                        wh2Var.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var);
                                        break;
                                    case 1:
                                        wa2 wa2Var = za2Var4.R0;
                                        long j32 = za2Var4.C0;
                                        if (!za2Var4.s.g()) {
                                            TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                            if (X1 == null) {
                                                TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                                TLRPC.ChatPhoto chatPhoto = M02.photo;
                                                if (chatPhoto != null && chatPhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                                    int i112 = chatPhoto2.dc_id;
                                                    if (i112 != 0) {
                                                        chatPhoto2.photo_big.dc_id = i112;
                                                    }
                                                    TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                                    if (chatFull4 != null) {
                                                        TLRPC.Photo photo = chatFull4.chat_photo;
                                                        if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                            sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                                        }
                                                    }
                                                    PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            } else {
                                                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                                if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                                    PhotoViewer.r0().T1(null, za2Var4, null);
                                                    TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                                    int i122 = userProfilePhoto2.dc_id;
                                                    if (i122 != 0) {
                                                        userProfilePhoto2.photo_big.dc_id = i122;
                                                    }
                                                    PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2:
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", za2Var4.w0);
                                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                                        wh2 wh2Var2 = new wh2(bundle2);
                                        wh2Var2.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var2);
                                        break;
                                    case 3:
                                        za2Var4.presentFragment(new uv0(za2Var4.w0));
                                        break;
                                    case 4:
                                        za2Var4.presentFragment(new uh1(-za2Var4.w0));
                                        break;
                                    case 5:
                                        za2Var4.presentFragment(new dh1(za2Var4.x0));
                                        break;
                                    case 6:
                                        za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                                        break;
                                    case 7:
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("bot_id", za2Var4.C0);
                                        za2Var4.presentFragment(new cg1(bundle3));
                                        break;
                                    case 8:
                                        za2Var4.presentFragment(new ec(za2Var4.C0));
                                        break;
                                    case 9:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                                        break;
                                    case 10:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                                        break;
                                    case 11:
                                        q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                                        break;
                                    case 12:
                                        za2Var4.n0();
                                        break;
                                    case 13:
                                        za2Var4.i0();
                                        break;
                                    case 14:
                                        za2 za2Var5 = this.b;
                                        xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                                        break;
                                    case 15:
                                        if (ul.J1(za2Var4)) {
                                            lh6 lh6Var = new lh6(4);
                                            lh6Var.m0 = -za2Var4.w0;
                                            TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                            if (chatFull5 != null) {
                                                TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                                if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                    lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                                }
                                            }
                                            lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                            za2Var4.presentFragment(lh6Var);
                                            break;
                                        }
                                        break;
                                    case 16:
                                        long j42 = za2Var4.w0;
                                        ksb ksbVar72 = za2Var4.I;
                                        boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                                        ob2 ob2Var = new ob2(null);
                                        ob2Var.N = new ArrayList();
                                        ob2Var.O = new ArrayList();
                                        ob2Var.Q = new ArrayList();
                                        ob2Var.d0 = true;
                                        ob2Var.g0 = new ArrayList();
                                        ob2Var.p0 = new HashMap();
                                        ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                                        ob2Var.t0 = false;
                                        ob2Var.a0 = j42;
                                        ob2Var.o0 = z62;
                                        TLRPC.ChatFull chatFull6 = za2Var4.y0;
                                        ob2Var.Z = chatFull6;
                                        if (chatFull6 != null) {
                                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                            if (tL_chatInviteExported != null) {
                                                ob2Var.m0 = tL_chatInviteExported;
                                            } else {
                                                ob2Var.d0(false);
                                            }
                                        }
                                        za2Var4.presentFragment(ob2Var);
                                        break;
                                    case 17:
                                        long j5 = za2Var4.w0;
                                        hc2 hc2Var = new hc2(null);
                                        hc2Var.w = new ArrayList();
                                        hc2Var.P = false;
                                        hc2Var.Q = false;
                                        hc2Var.F = j5;
                                        TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                                        hc2Var.f = M022;
                                        hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                                        hc2Var.h = za2Var4.y0;
                                        za2Var4.presentFragment(hc2Var);
                                        break;
                                    case 18:
                                        eq8 eq8Var = new eq8(za2Var4.w0);
                                        eq8Var.s = new ta2(za2Var4, b62);
                                        za2Var4.presentFragment(eq8Var);
                                        break;
                                    case 19:
                                        za2Var4.f0();
                                        break;
                                    case 20:
                                        mg5 mg5Var = new mg5(-za2Var4.x0.id);
                                        mg5Var.c = za2Var4.M0;
                                        mg5Var.m0 = za2Var4;
                                        za2Var4.presentFragment(mg5Var);
                                        break;
                                    case 21:
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putLong("chat_id", za2Var4.w0);
                                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                                        wh2 wh2Var3 = new wh2(bundle4);
                                        wh2Var3.B0(za2Var4.y0);
                                        za2Var4.presentFragment(wh2Var3);
                                        break;
                                    case 22:
                                        to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                                        TLRPC.ChatFull chatFull7 = za2Var4.y0;
                                        to6Var.m0(chatFull7, chatFull7.exported_invite);
                                        za2Var4.presentFragment(to6Var);
                                        break;
                                    case 23:
                                        if (!se2.V(za2Var4.x0)) {
                                            Bundle bundle5 = new Bundle();
                                            bundle5.putLong("chat_id", za2Var4.w0);
                                            ze2 ze2Var = new ze2(bundle5);
                                            TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                            ze2Var.b = chatFull8;
                                            if (chatFull8 != null) {
                                                if (ze2Var.a == null) {
                                                    ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                                }
                                                ze2Var.d = new ArrayList();
                                                TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                                if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                                    ze2Var.w = (byte) 0;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                                    ze2Var.w = (byte) 2;
                                                } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                                    TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                                    while (r9 < tL_chatReactionsSome.reactions.size()) {
                                                        if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                            ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                                        }
                                                        r9++;
                                                    }
                                                    ze2Var.w = (byte) 1;
                                                }
                                            }
                                            za2Var4.presentFragment(ze2Var);
                                            break;
                                        } else {
                                            za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                            break;
                                        }
                                    default:
                                        Bundle j6 = ez6.j(9, "chatMode");
                                        j6.putLong("chat_id", za2Var4.w0);
                                        j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                                        za2Var4.presentFragment(new gw1(j6));
                                        break;
                                }
                            }
                        });
                    }
                    za2Var.S.addView(za2Var.P, n0f.o(-1, -2));
                    ksbVar = za2Var.f0;
                    if (ksbVar != null) {
                        za2Var.S.addView(ksbVar, n0f.o(-1, -2));
                    }
                    if (!za2Var.J0 && !za2Var.x0.gigagroup) {
                        za2Var.S.addView(za2Var.Y, n0f.o(-1, -2));
                    }
                    if (!za2Var.J0) {
                        za2Var.S.addView(za2Var.W, n0f.o(-1, -2));
                    }
                    za2Var.S.addView(za2Var.X, n0f.o(-1, -2));
                    za2Var.S.addView(za2Var.U, n0f.o(-1, -2));
                    ksbVar2 = za2Var.V;
                    if (ksbVar2 != null && (chatFull = za2Var.y0) != null && chatFull.requests_pending > 0) {
                        za2Var.S.addView(ksbVar2, n0f.o(-1, -2));
                    }
                    if (za2Var.J0) {
                        za2Var.S.addView(za2Var.W, n0f.o(-1, -2));
                    }
                    if (!za2Var.J0 || za2Var.x0.gigagroup) {
                        i7 = -2;
                        i8 = -1;
                        za2Var.S.addView(za2Var.Y, n0f.o(-1, -2));
                    } else {
                        i7 = -2;
                        i8 = -1;
                    }
                    ksbVar3 = za2Var.b0;
                    if (ksbVar3 != null) {
                        za2Var.S.addView(ksbVar3, n0f.o(i8, i7));
                    }
                    ksbVar4 = za2Var.Z;
                    if (ksbVar4 != null) {
                        za2Var.S.addView(ksbVar4, n0f.o(i8, i7));
                    }
                    ksbVar5 = za2Var.a0;
                    if (ksbVar5 != null) {
                        za2Var.S.addView(ksbVar5, n0f.o(i8, i7));
                    }
                    if (za2Var.a0 != null && za2Var.getMessagesController().n4.N2.f() && se2.V(za2Var.x0)) {
                        za2Var.a0.setVisibility(0);
                    }
                    ksbVar6 = za2Var.Z;
                    if (ksbVar6 != null) {
                        ksb ksbVar25 = za2Var.a0;
                        ksbVar6.setNeedDivider(ksbVar25 != null && ksbVar25.getVisibility() == 0);
                    }
                }
            }
            i6 = 0;
            ksbVar15.setVisibility(i6);
            final byte b162 = 21;
            za2Var.Y.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b162;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M022;
                            hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            ksb ksbVar162 = new ksb(context2);
            za2Var.W = ksbVar162;
            qwb.Q(ksbVar162, svb.M0(false), mwbVar, qwb.M(i13));
            final byte b172 = 22;
            za2Var.W.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b172;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M022;
                            hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            ksb ksbVar172 = new ksb(context2);
            za2Var.P = ksbVar172;
            qwb.Q(ksbVar172, svb.M0(false), mwbVar, qwb.M(i13));
            final byte b182 = 23;
            za2Var.P.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b182;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M022;
                            hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            if (se2.y(28, za2Var.x0)) {
            }
            ksb ksbVar192 = new ksb(context2);
            za2Var.X = ksbVar192;
            final byte b202 = 0;
            qwb.Q(ksbVar192, svb.M0(false), mwbVar, qwb.M(i13));
            za2Var.X.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b202;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M022;
                            hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            ksb ksbVar202 = new ksb(context2);
            za2Var.U = ksbVar202;
            qwb.Q(ksbVar202, svb.M0(false), mwbVar, qwb.M(i13));
            final byte b212 = 2;
            za2Var.U.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b212;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M022;
                            hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            if (!se2.V(za2Var.x0)) {
            }
            ksb ksbVar222 = new ksb(context2);
            za2Var.a0 = ksbVar222;
            ksbVar222.o(R.drawable.menu_feature_premium, b0(fg6.L0(2131752439)), false);
            qwb.Q(za2Var.a0, svb.M0(false), mwbVar, qwb.M(i13));
            final byte b232 = 4;
            za2Var.a0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b232;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M022;
                            hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            za2Var.a0.setVisibility(8);
            if (!se2.T(za2Var.x0)) {
            }
            ksb ksbVar232 = new ksb(context2);
            za2Var.Z = ksbVar232;
            ksbVar232.o(R.drawable.msg_log, fg6.L0(2131751037), false);
            qwb.Q(za2Var.Z, svb.M0(false), mwbVar, qwb.M(i13));
            final byte b242 = 5;
            za2Var.Z.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b242;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M02 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M02.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M02.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M02.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M022 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M022;
                            hc2Var.s = se2.T(M022) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            if (se2.R(za2Var.x0)) {
            }
            za2Var.S.addView(za2Var.P, n0f.o(-1, -2));
            ksbVar = za2Var.f0;
            if (ksbVar != null) {
            }
            if (!za2Var.J0) {
                za2Var.S.addView(za2Var.Y, n0f.o(-1, -2));
            }
            if (!za2Var.J0) {
            }
            za2Var.S.addView(za2Var.X, n0f.o(-1, -2));
            za2Var.S.addView(za2Var.U, n0f.o(-1, -2));
            ksbVar2 = za2Var.V;
            if (ksbVar2 != null) {
                za2Var.S.addView(ksbVar2, n0f.o(-1, -2));
            }
            if (za2Var.J0) {
            }
            if (za2Var.J0) {
            }
            i7 = -2;
            i8 = -1;
            za2Var.S.addView(za2Var.Y, n0f.o(-1, -2));
            ksbVar3 = za2Var.b0;
            if (ksbVar3 != null) {
            }
            ksbVar4 = za2Var.Z;
            if (ksbVar4 != null) {
            }
            ksbVar5 = za2Var.a0;
            if (ksbVar5 != null) {
            }
            if (za2Var.a0 != null) {
                za2Var.a0.setVisibility(0);
            }
            ksbVar6 = za2Var.Z;
            if (ksbVar6 != null) {
            }
        }
        if (za2Var.D0 != null) {
            ksb ksbVar26 = new ksb(context2);
            za2Var.l0 = ksbVar26;
            kg0 M02 = svb.M0(false);
            int i14 = svb.i6;
            qwb.Q(ksbVar26, M02, mwbVar, qwb.M(i14));
            za2Var.l0.setPrioritizeTitleOverValue(true);
            za2Var.S.addView(za2Var.l0, n0f.o(-1, -2));
            final byte b26 = 7;
            za2Var.l0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b26;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M0222 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M0222;
                            hc2Var.s = se2.T(M0222) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            za2Var.w0();
            ksb ksbVar27 = new ksb(context2);
            za2Var.o0 = ksbVar27;
            qwb.Q(ksbVar27, svb.M0(false), mwbVar, qwb.M(i14));
            za2Var.o0.s(b0(fg6.L0(2131754331)), charSequence, R.drawable.msg_shareout, true);
            za2Var.S.addView(za2Var.o0, n0f.o(-1, -2));
            za2Var.o0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b15;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M0222 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M0222;
                            hc2Var.s = se2.T(M0222) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            za2Var.o0.h(45, za2Var.E0 == null, false);
            TLRPC.UserFull userFull = za2Var.E0;
            if (userFull != null) {
                ksb ksbVar28 = za2Var.o0;
                if (userFull.starref_program == null) {
                    format = fg6.L0(2131754330);
                    z2 = false;
                } else {
                    z2 = false;
                    format = String.format(Locale.US, "%.1f%%", Float.valueOf(r0.commission_permille / 10.0f));
                }
                ksbVar28.w(format, z2);
            }
            if (!za2Var.getMessagesController().n4.M2.f()) {
                za2Var.o0.setVisibility(8);
            }
            ksb ksbVar29 = new ksb(context2);
            za2Var.p0 = ksbVar29;
            qwb.Q(ksbVar29, svb.M0(false), mwbVar, qwb.M(i14));
            za2Var.p0.o(R.drawable.msg_log, fg6.L0(2131753078), true);
            za2Var.S.addView(za2Var.p0, n0f.o(-1, -2));
            final byte b27 = 9;
            za2Var.p0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b27;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M0222 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M0222;
                            hc2Var.s = se2.T(M0222) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            ksb ksbVar30 = new ksb(context2);
            za2Var.q0 = ksbVar30;
            qwb.Q(ksbVar30, svb.M0(false), mwbVar, qwb.M(i14));
            za2Var.q0.o(R.drawable.msg_media, fg6.L0(2131753079), true);
            za2Var.S.addView(za2Var.q0, n0f.o(-1, -2));
            final byte b28 = 10;
            za2Var.q0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b28;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M0222 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M0222;
                            hc2Var.s = se2.T(M0222) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            ksb ksbVar31 = new ksb(context2);
            za2Var.r0 = ksbVar31;
            qwb.Q(ksbVar31, svb.M0(false), mwbVar, qwb.M(i14));
            za2Var.r0.o(R.drawable.msg_bot, fg6.L0(2131753087), true);
            za2Var.S.addView(za2Var.r0, n0f.o(-1, -2));
            final byte b29 = 11;
            za2Var.r0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b29;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M0222 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M0222;
                            hc2Var.s = se2.T(M0222) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
        }
        TLRPC.Chat chat4 = za2Var.x0;
        if (chat4 != null) {
            if (!se2.N(chat4)) {
                za2Var.S.setVisibility(8);
                za2Var.H.setVisibility(8);
            }
            u1Var.addView(new xja(context2), n0f.o(-1, -2));
        } else if (za2Var.D0 != null) {
            za2Var.s0 = new atb(12, za2Var.resourceProvider, context2);
            String L0 = fg6.L0(2131753029);
            SpannableString valueOf = SpannableString.valueOf(L0);
            int indexOf = L0.indexOf("@BotFather");
            if (indexOf != -1) {
                valueOf.setSpan(new ya2((byte) 0), indexOf, indexOf + 10, 33);
            }
            za2Var.s0.setText(valueOf);
            u1Var.addView(za2Var.s0, n0f.o(-1, -2));
            ksb ksbVar32 = new ksb(context2);
            za2Var.u0 = ksbVar32;
            kg0 M03 = svb.M0(true);
            mwb M = qwb.M(i);
            int i15 = svb.i6;
            qwb.Q(ksbVar32, M03, M, qwb.M(i15));
            za2Var.u0.o(R.drawable.menu_factcheck, fg6.L0(2131752903), false);
            ksb ksbVar33 = za2Var.u0;
            int i16 = svb.q6;
            ksbVar33.g(i16, i16);
            u1Var.addView(za2Var.u0, n0f.o(-1, -2));
            final byte b30 = 13;
            za2Var.u0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b30;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j5 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j5;
                            TLRPC.Chat M0222 = hc2Var.getMessagesController().M0(Long.valueOf(j5));
                            hc2Var.f = M0222;
                            hc2Var.s = se2.T(M0222) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            atb atbVar2 = new atb(12, za2Var.resourceProvider, context2);
            za2Var.t0 = atbVar2;
            atbVar2.setFixedSize(12);
            u1Var.addView(za2Var.t0, n0f.o(-1, -2));
            ksb ksbVar34 = za2Var.u0;
            TLRPC.UserFull userFull2 = za2Var.E0;
            ksbVar34.setVisibility((userFull2 == null || (botInfo2 = userFull2.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            atb atbVar3 = za2Var.t0;
            TLRPC.UserFull userFull3 = za2Var.E0;
            atbVar3.setVisibility((userFull3 == null || (botInfo = userFull3.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            TLRPC.User user2 = za2Var.D0;
            if (user2.bot && user2.bot_can_edit) {
                LinearLayout linearLayout7 = new LinearLayout(context2);
                za2Var.T = linearLayout7;
                linearLayout7.setOrientation(1);
                u1Var.addView(za2Var.T, n0f.o(-1, -2));
                vj5 vj5Var = new vj5(context2);
                vj5Var.setText(fg6.L0(2131753098));
                za2Var.T.addView(vj5Var, n0f.o(-1, -2));
                ksb ksbVar35 = new ksb(context2);
                za2Var.m0 = ksbVar35;
                qwb.Q(ksbVar35, svb.M0(false), mwbVar, qwb.M(i15));
                za2Var.m0.setPrioritizeTitleOverValue(true);
                za2Var.T.addView(za2Var.m0, n0f.o(-1, -2));
                final ou0 g = ou0.g(za2Var.currentAccount);
                final byte b31 = 0;
                za2Var.m0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: oa2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = za2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b31;
                        ou0 ou0Var = g;
                        za2 za2Var4 = this.b;
                        switch (b32) {
                            case 0:
                                long j5 = za2Var4.C0;
                                if (ou0Var.h(j5, false) != null) {
                                    za2Var4.presentFragment(new eu0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = za2Var4.C0;
                                if (ou0Var.h(j6, false) != null) {
                                    za2Var4.presentFragment(new eu0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.m(j3)) {
                    long i17 = g.i(j3);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i17 > 0) {
                        double d = i17 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) ul.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            i5 = i15;
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                            za2Var.m0.s(fg6.L0(2131753096), spannableStringBuilder, R.drawable.outline_gram_24, true);
                        }
                    }
                    i5 = i15;
                    za2Var.m0.s(fg6.L0(2131753096), spannableStringBuilder, R.drawable.outline_gram_24, true);
                } else {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x");
                    spannableStringBuilder2.setSpan(new of6(ul.M(30.0f), za2Var.m0.c), 0, spannableStringBuilder2.length(), 33);
                    za2Var.m0.s(fg6.L0(2131753096), spannableStringBuilder2, R.drawable.outline_gram_24, false);
                    i5 = i15;
                }
                za2Var.m0.setVisibility(g.b(j3) ? 0 : 8);
                ksb ksbVar36 = new ksb(context2);
                za2Var.n0 = ksbVar36;
                qwb.Q(ksbVar36, svb.M0(false), null, qwb.M(i5));
                final byte b32 = 1;
                za2Var.n0.setPrioritizeTitleOverValue(true);
                za2Var.T.addView(za2Var.n0, n0f.o(-1, -2));
                za2Var.n0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: oa2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = za2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        ou0 ou0Var = g;
                        za2 za2Var4 = this.b;
                        switch (b322) {
                            case 0:
                                long j5 = za2Var4.C0;
                                if (ou0Var.h(j5, false) != null) {
                                    za2Var4.presentFragment(new eu0(1, j5));
                                    break;
                                }
                                break;
                            default:
                                long j6 = za2Var4.C0;
                                if (ou0Var.h(j6, false) != null) {
                                    za2Var4.presentFragment(new eu0(0, j6));
                                    break;
                                }
                                break;
                        }
                    }
                });
                if (g.h(j3, false) != null) {
                    ksb ksbVar37 = za2Var.n0;
                    String L02 = fg6.L0(2131753097);
                    if (g.c(j3).amount <= 0) {
                        b1 = charSequence;
                        z = false;
                    } else {
                        z = false;
                        b1 = c7b.b1(false, TextUtils.concat("XTR", c7b.I0(g.c(j3), 0.85f, ' ')), 0.85f, null);
                    }
                    ksbVar37.s(L02, b1, R.drawable.menu_premium_main, z);
                } else {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x");
                    spannableStringBuilder3.setSpan(new of6(ul.M(30.0f), za2Var.n0.c), 0, spannableStringBuilder3.length(), 33);
                    za2Var.n0.s(fg6.L0(2131753097), spannableStringBuilder3, R.drawable.menu_premium_main, false);
                }
                za2Var.n0.setVisibility(g.a(j3) ? 0 : 8);
                atb atbVar4 = new atb(12, za2Var.getResourceProvider(), context2);
                atbVar4.setFixedSize(12);
                atbVar4.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(atbVar4, n0f.o(-1, 12));
                za2Var.T.setVisibility((za2Var.n0.getVisibility() == 0 || za2Var.m0.getVisibility() == 0) ? 0 : 8);
            }
        }
        TLRPC.Chat chat5 = za2Var.x0;
        final byte b33 = 14;
        if ((chat5 == null || !chat5.creator) && !((user = za2Var.D0) != null && user.bot && user.bot_can_edit)) {
            za2Var2 = za2Var;
        } else {
            if (chat5 != null) {
                j = chat5.linked_community_id;
                j2 = -chat5.id;
            } else {
                TLRPC.User user3 = za2Var.D0;
                j = user3.linked_community_id;
                j2 = user3.id;
            }
            final long j5 = j;
            final boolean z8 = za2Var.D0 != null;
            if (j5 != 0) {
                up2 up2Var = new up2(context2, za2Var.resourceProvider);
                za2Var.h0 = up2Var;
                up2Var.a(za2Var.currentAccount, za2Var.getMessagesController().M0(Long.valueOf(j5)));
                up2 up2Var2 = za2Var.h0;
                final byte b34 = 0;
                kg0 M04 = svb.M0(false);
                int i18 = svb.i6;
                qwb.Q(up2Var2, M04, null, qwb.M(i18));
                za2Var.h0.setOnClickListener(new View.OnClickListener(za2Var) { // from class: pa2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = za2Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b34) {
                            case 0:
                                za2 za2Var4 = this.b;
                                qh7 messagesController = za2Var4.getMessagesController();
                                long j6 = j5;
                                if (!se2.N(messagesController.M0(Long.valueOf(j6)))) {
                                    za2Var4.showDialog(new sq2(za2Var4, j6, null, null));
                                    break;
                                } else {
                                    za2Var4.presentFragment(new sp2(ez6.k(j6, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new lp2(ez6.k(j5, "dialog_id")));
                                break;
                        }
                    }
                });
                u1Var.addView(za2Var.h0, n0f.o(-1, -2));
                ksb ksbVar38 = new ksb(context2);
                za2Var.j0 = ksbVar38;
                ksbVar38.o(R.drawable.outline_community_remove_24, fg6.L0(z8 ? 2131751842 : za2Var.J0 ? 2131751841 : 2131751840), false);
                ksb ksbVar39 = za2Var.j0;
                int i19 = svb.p7;
                ksbVar39.g(i19, i19);
                qwb.Q(za2Var.j0, svb.M0(false), null, qwb.M(i18));
                za2Var2 = za2Var;
                za2Var.j0.setOnClickListener(new View.OnClickListener() { // from class: qa2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String M05 = fg6.M0(2131751873, null);
                        za2 za2Var4 = za2.this;
                        xj.s0(za2Var4, M05, fg6.M0(z8 ? 2131751875 : za2Var4.J0 ? 2131751874 : 2131751872, null), fg6.M0(2131745996, null), true, new z30(za2Var4, j2, j5, (byte) 2));
                    }
                });
                u1Var.addView(za2Var2.j0, n0f.o(-1, -2));
                atb atbVar5 = new atb(12, za2Var2.getResourceProvider(), context2);
                za2Var2.k0 = atbVar5;
                atbVar5.setFixedSize(14);
                za2Var2.k0.setTag(R.id.fit_width_tag, 1);
                u1Var.addView(za2Var2.k0, n0f.o(-1, 14));
            } else {
                za2Var2 = za2Var;
                ksb ksbVar40 = new ksb(context2);
                za2Var2.g0 = ksbVar40;
                ksbVar40.g(svb.v6, svb.u6);
                qwb.V(za2Var2.g0.getTextView(), svb.Xl);
                qwb.Q(za2Var2.g0, svb.M0(false), null, qwb.M(svb.i6));
                za2Var2.g0.o(R.drawable.msg_groups, fg6.L0(z8 ? 2131751939 : za2Var2.J0 ? 2131751937 : 2131751934), false);
                final byte b35 = 1;
                za2Var2.g0.setOnClickListener(new View.OnClickListener(za2Var2) { // from class: pa2
                    public final /* synthetic */ za2 b;

                    {
                        this.b = za2Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (b35) {
                            case 0:
                                za2 za2Var4 = this.b;
                                qh7 messagesController = za2Var4.getMessagesController();
                                long j6 = j2;
                                if (!se2.N(messagesController.M0(Long.valueOf(j6)))) {
                                    za2Var4.showDialog(new sq2(za2Var4, j6, null, null));
                                    break;
                                } else {
                                    za2Var4.presentFragment(new sp2(ez6.k(j6, "community_id")));
                                    break;
                                }
                            default:
                                this.b.presentFragment(new lp2(ez6.k(j2, "dialog_id")));
                                break;
                        }
                    }
                });
                atb atbVar6 = new atb(12, za2Var2.resourceProvider, context2);
                za2Var2.i0 = atbVar6;
                atbVar6.setText(fg6.L0(z8 ? 2131751938 : za2Var2.J0 ? 2131751936 : 2131751933));
                u1Var.addView(za2Var2.g0, n0f.o(-1, -2));
                u1Var.addView(za2Var2.i0, n0f.o(-1, -2));
            }
        }
        TLRPC.Chat chat6 = za2Var2.x0;
        if (chat6 != null && chat6.creator) {
            FrameLayout frameLayout2 = new FrameLayout(context2);
            za2Var2.d0 = frameLayout2;
            u1Var.addView(frameLayout2, n0f.o(-1, -2));
            iub iubVar = new iub(context2);
            za2Var2.e0 = iubVar;
            qwb.X(iubVar.getTextView(), svb.p7, null);
            qwb.Q(za2Var2.e0, svb.M0(false), null, qwb.M(svb.i6));
            if (za2Var2.D0 != null) {
                za2Var2.e0.b(fg6.L0(2131751524), false);
            } else {
                boolean z9 = za2Var2.J0;
                iub iubVar2 = za2Var2.e0;
                if (z9) {
                    iubVar2.b(fg6.L0(2131752389), false);
                } else {
                    iubVar2.b(fg6.L0(2131751530), false);
                }
            }
            za2Var2.d0.addView(za2Var2.e0, n0f.c(-2.0f, -1));
            za2Var2.e0.setOnClickListener(new View.OnClickListener(za2Var2) { // from class: na2
                public final /* synthetic */ za2 b;

                {
                    this.b = za2Var2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b52 = b33;
                    byte b62 = 4;
                    sr5 sr5Var = null;
                    za2 za2Var4 = this.b;
                    switch (b52) {
                        case 0:
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", za2Var4.w0);
                            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
                            wh2 wh2Var = new wh2(bundle);
                            wh2Var.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var);
                            break;
                        case 1:
                            wa2 wa2Var = za2Var4.R0;
                            long j32 = za2Var4.C0;
                            if (!za2Var4.s.g()) {
                                TLRPC.User X1 = j32 == 0 ? null : za2Var4.getMessagesController().X1(Long.valueOf(j32));
                                if (X1 == null) {
                                    TLRPC.Chat M022 = za2Var4.getMessagesController().M0(Long.valueOf(za2Var4.w0));
                                    TLRPC.ChatPhoto chatPhoto = M022.photo;
                                    if (chatPhoto != null && chatPhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.ChatPhoto chatPhoto2 = M022.photo;
                                        int i112 = chatPhoto2.dc_id;
                                        if (i112 != 0) {
                                            chatPhoto2.photo_big.dc_id = i112;
                                        }
                                        TLRPC.ChatFull chatFull4 = za2Var4.y0;
                                        if (chatFull4 != null) {
                                            TLRPC.Photo photo = chatFull4.chat_photo;
                                            if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                                                sr5Var = sr5.j(za2Var4.y0.chat_photo.video_sizes.get(0), za2Var4.y0.chat_photo);
                                            }
                                        }
                                        PhotoViewer.r0().m1(null, M022.photo.photo_big, null, sr5Var, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                } else {
                                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                                    if (userProfilePhoto != null && userProfilePhoto.photo_big != null) {
                                        PhotoViewer.r0().T1(null, za2Var4, null);
                                        TLRPC.UserProfilePhoto userProfilePhoto2 = X1.photo;
                                        int i122 = userProfilePhoto2.dc_id;
                                        if (i122 != 0) {
                                            userProfilePhoto2.photo_big.dc_id = i122;
                                        }
                                        PhotoViewer.r0().m1(null, X1.photo.photo_big, null, null, null, null, null, 0, wa2Var, null, 0L, 0L, 0L, true, null, null);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 2:
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("chat_id", za2Var4.w0);
                            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                            wh2 wh2Var2 = new wh2(bundle2);
                            wh2Var2.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var2);
                            break;
                        case 3:
                            za2Var4.presentFragment(new uv0(za2Var4.w0));
                            break;
                        case 4:
                            za2Var4.presentFragment(new uh1(-za2Var4.w0));
                            break;
                        case 5:
                            za2Var4.presentFragment(new dh1(za2Var4.x0));
                            break;
                        case 6:
                            za2Var4.presentFragment(l9b.e0(za2Var4.x0, false));
                            break;
                        case 7:
                            Bundle bundle3 = new Bundle();
                            bundle3.putLong("bot_id", za2Var4.C0);
                            za2Var4.presentFragment(new cg1(bundle3));
                            break;
                        case 8:
                            za2Var4.presentFragment(new ec(za2Var4.C0));
                            break;
                        case 9:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-intro");
                            break;
                        case 10:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0) + "-commands");
                            break;
                        case 11:
                            q11.u(view.getContext(), "https://t.me/BotFather?start=" + za2.e0(za2Var4.D0));
                            break;
                        case 12:
                            za2Var4.n0();
                            break;
                        case 13:
                            za2Var4.i0();
                            break;
                        case 14:
                            za2 za2Var5 = this.b;
                            xj.r(za2Var5, false, za2Var5.x0, null, false, true, true, false, new ta2(za2Var5, (byte) 7));
                            break;
                        case 15:
                            if (ul.J1(za2Var4)) {
                                lh6 lh6Var = new lh6(4);
                                lh6Var.m0 = -za2Var4.w0;
                                TLRPC.ChatFull chatFull5 = za2Var4.y0;
                                if (chatFull5 != null) {
                                    TLRPC.ChannelLocation channelLocation = chatFull5.location;
                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                        lh6Var.I0 = (TLRPC.TL_channelLocation) channelLocation;
                                    }
                                }
                                lh6Var.M0 = new ta2(za2Var4, (byte) 6);
                                za2Var4.presentFragment(lh6Var);
                                break;
                            }
                            break;
                        case 16:
                            long j42 = za2Var4.w0;
                            ksb ksbVar72 = za2Var4.I;
                            boolean z62 = ksbVar72 != null && ksbVar72.getVisibility() == 0;
                            ob2 ob2Var = new ob2(null);
                            ob2Var.N = new ArrayList();
                            ob2Var.O = new ArrayList();
                            ob2Var.Q = new ArrayList();
                            ob2Var.d0 = true;
                            ob2Var.g0 = new ArrayList();
                            ob2Var.p0 = new HashMap();
                            ob2Var.r0 = new bb2(ob2Var, (byte) 5);
                            ob2Var.t0 = false;
                            ob2Var.a0 = j42;
                            ob2Var.o0 = z62;
                            TLRPC.ChatFull chatFull6 = za2Var4.y0;
                            ob2Var.Z = chatFull6;
                            if (chatFull6 != null) {
                                TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull6.exported_invite;
                                if (tL_chatInviteExported != null) {
                                    ob2Var.m0 = tL_chatInviteExported;
                                } else {
                                    ob2Var.d0(false);
                                }
                            }
                            za2Var4.presentFragment(ob2Var);
                            break;
                        case 17:
                            long j52 = za2Var4.w0;
                            hc2 hc2Var = new hc2(null);
                            hc2Var.w = new ArrayList();
                            hc2Var.P = false;
                            hc2Var.Q = false;
                            hc2Var.F = j52;
                            TLRPC.Chat M0222 = hc2Var.getMessagesController().M0(Long.valueOf(j52));
                            hc2Var.f = M0222;
                            hc2Var.s = se2.T(M0222) && !hc2Var.f.megagroup;
                            hc2Var.h = za2Var4.y0;
                            za2Var4.presentFragment(hc2Var);
                            break;
                        case 18:
                            eq8 eq8Var = new eq8(za2Var4.w0);
                            eq8Var.s = new ta2(za2Var4, b62);
                            za2Var4.presentFragment(eq8Var);
                            break;
                        case 19:
                            za2Var4.f0();
                            break;
                        case 20:
                            mg5 mg5Var = new mg5(-za2Var4.x0.id);
                            mg5Var.c = za2Var4.M0;
                            mg5Var.m0 = za2Var4;
                            za2Var4.presentFragment(mg5Var);
                            break;
                        case 21:
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong("chat_id", za2Var4.w0);
                            bundle4.putInt(TeXSymbolParser.TYPE_ATTR, (!(za2Var4.J0 || za2Var4.x0.gigagroup) || se2.Y(za2Var4.x0)) ? 3 : 0);
                            wh2 wh2Var3 = new wh2(bundle4);
                            wh2Var3.B0(za2Var4.y0);
                            za2Var4.presentFragment(wh2Var3);
                            break;
                        case 22:
                            to6 to6Var = new to6(za2Var4.w0, 0, 0L);
                            TLRPC.ChatFull chatFull7 = za2Var4.y0;
                            to6Var.m0(chatFull7, chatFull7.exported_invite);
                            za2Var4.presentFragment(to6Var);
                            break;
                        case 23:
                            if (!se2.V(za2Var4.x0)) {
                                Bundle bundle5 = new Bundle();
                                bundle5.putLong("chat_id", za2Var4.w0);
                                ze2 ze2Var = new ze2(bundle5);
                                TLRPC.ChatFull chatFull8 = za2Var4.y0;
                                ze2Var.b = chatFull8;
                                if (chatFull8 != null) {
                                    if (ze2Var.a == null) {
                                        ze2Var.a = ze2Var.getMessagesController().M0(Long.valueOf(ze2Var.c));
                                    }
                                    ze2Var.d = new ArrayList();
                                    TLRPC.ChatReactions chatReactions = chatFull8.available_reactions;
                                    if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                                        ze2Var.w = (byte) 0;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsNone) {
                                        ze2Var.w = (byte) 2;
                                    } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                                        TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                                        while (r9 < tL_chatReactionsSome.reactions.size()) {
                                            if (tL_chatReactionsSome.reactions.get(r9) instanceof TLRPC.TL_reactionEmoji) {
                                                ze2Var.d.add(((TLRPC.TL_reactionEmoji) tL_chatReactionsSome.reactions.get(r9)).emoticon);
                                            }
                                            r9++;
                                        }
                                        ze2Var.w = (byte) 1;
                                    }
                                }
                                za2Var4.presentFragment(ze2Var);
                                break;
                            } else {
                                za2Var4.presentFragment(new ma2(za2Var4.w0, za2Var4.y0));
                                break;
                            }
                        default:
                            Bundle j6 = ez6.j(9, "chatMode");
                            j6.putLong("chat_id", za2Var4.w0);
                            j6.putLong("welcome_messages_chat_id", za2Var4.w0);
                            za2Var4.presentFragment(new gw1(j6));
                            break;
                    }
                }
            });
            u1Var.addView(new xja(context2), n0f.o(-1, -2));
        }
        UndoView undoView = new UndoView(context2);
        za2Var2.c = undoView;
        mz0Var.addView(undoView, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        tw3 tw3Var6 = za2Var2.w;
        TLRPC.User user4 = za2Var2.D0;
        tw3Var6.setText(yx3.l(user4 != null ? nx2.p(user4) : za2Var2.x0.title, za2Var2.w.getEditText().getPaint().getFontMetricsInt(), true));
        tw3 tw3Var7 = za2Var2.w;
        tw3Var7.setSelection(tw3Var7.p());
        TLRPC.ChatFull chatFull4 = za2Var2.y0;
        if (chatFull4 != null) {
            za2Var2.F.setText(chatFull4.about);
        } else {
            TLRPC.UserFull userFull4 = za2Var2.E0;
            if (userFull4 != null) {
                za2Var2.F.setText(userFull4.about);
            }
        }
        za2Var2.p0();
        za2Var2.u0(true, false);
        return za2Var2.fragmentView;
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList == null || arrayList.isEmpty()) {
            str = null;
        } else {
            k97 k97Var = (k97) f10.g(1, arrayList);
            str = !TextUtils.isEmpty(k97Var.z) ? k97Var.z.toString() : !TextUtils.isEmpty(k97Var.v) ? k97Var.v.toString() : "";
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = fg6.M0(2131742392, null);
        }
        this.f0.u(fg6.M0(2131742398, null), str, false, R.drawable.menu_welcome_messages, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        if (java.lang.Math.max(r13 == null ? 0 : r13.participants_count, r12.x0.participants_count) >= getMessagesController().n4.z1.f()) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // ut7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        boolean z;
        ksb ksbVar;
        EditTextBoldCursor editTextBoldCursor;
        int i3 = yt7.V;
        boolean z2 = true;
        long j = this.C0;
        int i4 = 0;
        if (i == i3) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.w0) {
                if (this.y0 == null && (editTextBoldCursor = this.F) != null) {
                    editTextBoldCursor.setText(chatFull.about);
                }
                boolean z3 = this.y0 == null;
                this.y0 = chatFull;
                d0();
                if (j != 0) {
                    this.G0 = false;
                } else {
                    if (!this.F0) {
                        TLRPC.ChatFull chatFull2 = this.y0;
                    }
                    TLRPC.ChatFull chatFull3 = this.y0;
                    if (chatFull3 == null || chatFull3.linked_chat_id == 0) {
                        z = true;
                        this.G0 = z;
                        ksbVar = this.R;
                        if (ksbVar != null) {
                            ksbVar.getCheckBox().setIcon(this.G0 ? 0 : R.drawable.permission_locked);
                        }
                    }
                    z = false;
                    this.G0 = z;
                    ksbVar = this.R;
                    if (ksbVar != null) {
                    }
                }
                if (se2.T(this.x0) && !this.y0.hidden_prehistory) {
                    z2 = false;
                }
                this.K0 = z2;
                u0(false, false);
                if (z3) {
                    m0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.w5) {
            long longValue = ((Long) objArr[0]).longValue();
            boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[2]).booleanValue();
            if (this.w0 == longValue) {
                this.F0 = booleanValue;
                this.H0 = booleanValue2;
                if (objArr.length > 3) {
                    this.I0 = ((Boolean) objArr[3]).booleanValue();
                }
                ksb ksbVar2 = this.R;
                if (ksbVar2 != null) {
                    ksbVar2.setChecked(this.F0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i5 = qh7.w5;
            if ((intValue & 2) != 0) {
                p0();
            }
            if ((intValue & 1) != 0) {
                w0();
                return;
            }
            return;
        }
        if (i == yt7.d1) {
            TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
            if (chat == null || chat.id != this.w0) {
                return;
            }
            TLRPC.TL_chatAdminRights tL_chatAdminRights = this.z0;
            if ((tL_chatAdminRights == null || tL_chatAdminRights.equals(chat.admin_rights)) && (((tL_chatBannedRights = this.A0) == null || tL_chatBannedRights.equals(chat.banned_rights)) && ((tL_chatBannedRights2 = this.B0) == null || tL_chatBannedRights2.equals(chat.default_banned_rights)))) {
                return;
            }
            fp5 fp5Var = this.parentLayout;
            if (fp5Var == null || fp5Var.getLastFragment() != this) {
                removeSelfFromStack();
                return;
            } else {
                finishFragment();
                return;
            }
        }
        if (i == yt7.c5) {
            long longValue2 = ((Long) objArr[0]).longValue();
            if (longValue2 == this.w0) {
                TLRPC.ChatFull N0 = getMessagesController().N0(longValue2);
                this.y0 = N0;
                if (N0 != null) {
                    this.L0 = N0.available_reactions;
                }
                x0(true);
                return;
            }
            return;
        }
        if (i != yt7.F3) {
            if (i == yt7.G0) {
                if (((Long) objArr[0]).longValue() == j) {
                    r0(getMessagesController().Y1(j));
                    return;
                }
                return;
            } else {
                if (i == yt7.P3) {
                    ((Long) objArr[0]).getClass();
                    return;
                }
                if (i == yt7.A1 && (-this.w0) == ((Long) objArr[0]).longValue()) {
                    fp5 fp5Var2 = this.parentLayout;
                    if (fp5Var2 == null || fp5Var2.getLastFragment() != this) {
                        removeSelfFromStack();
                        return;
                    } else {
                        finishFragment();
                        return;
                    }
                }
                return;
            }
        }
        if (((Long) objArr[0]).longValue() == j) {
            if (this.n0 != null) {
                ou0 g = ou0.g(this.currentAccount);
                this.n0.setVisibility(g.a(j) ? 0 : 8);
                this.n0.w(c7b.b1(false, TextUtils.concat("XTR", c7b.H0(g.c(j), 0.8f, ' ')), 0.85f, null), true);
                ksb ksbVar3 = this.l0;
                if (ksbVar3 != null) {
                    ksbVar3.setNeedDivider(g.a(j) || g.b(j));
                }
                this.T.setVisibility((this.n0.getVisibility() == 0 || this.m0.getVisibility() == 0) ? 0 : 8);
            }
            if (this.m0 != null) {
                ou0 g2 = ou0.g(this.currentAccount);
                this.m0.setVisibility(g2.b(j) ? 0 : 8);
                long i6 = g2.i(j);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i6 > 0) {
                    double d = i6 / 1.0E9d;
                    if (d > 1000.0d) {
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) ul.p0((int) d, 0));
                    } else {
                        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                        decimalFormatSymbols.setDecimalSeparator('.');
                        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                        decimalFormat.setMinimumFractionDigits(2);
                        decimalFormat.setMaximumFractionDigits(3);
                        decimalFormat.setGroupingUsed(false);
                        spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                    }
                }
                this.m0.w(spannableStringBuilder, true);
                ksb ksbVar4 = this.l0;
                if (ksbVar4 != null) {
                    if (!g2.a(j) && !g2.b(j)) {
                        z2 = false;
                    }
                    ksbVar4.setNeedDivider(z2);
                }
                LinearLayout linearLayout = this.T;
                if (this.n0.getVisibility() != 0 && this.m0.getVisibility() != 0) {
                    i4 = 8;
                }
                linearLayout.setVisibility(i4);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.s.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.s.c && super.dismissDialogOnPause(dialog);
    }

    @Override // hs5
    public final boolean e() {
        return true;
    }

    public final void f0() {
        dj1 dj1Var = new dj1(-this.x0.id);
        dj1Var.m0 = this;
        presentFragment(dj1Var);
        qh7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", qh7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(wd wdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, di1 di1Var) {
        wdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        z86 z86Var = new z86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        z86Var.m1(di1Var);
        z86Var.l1(tL_premium_boostsStatus, true);
        z86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            z86Var.H2 = new kz1(this, M0, (byte) 24);
        }
        showDialog(z86Var);
    }

    @Override // hs5
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override // hs5
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q5a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xa2 xa2Var = this.c0;
        int i = svb.i6;
        arrayList.add(new swb(xa2Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.c0, 4, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.u6));
        arrayList.add(new swb(this.c0, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.v6));
        arrayList.add(new swb(this.U, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.X, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.W, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        ksb ksbVar = this.V;
        if (ksbVar != null) {
            arrayList.add(new swb(ksbVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        arrayList.add(new swb(this.Y, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.Z, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.J, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.O, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = svb.d6;
        arrayList.add(new swb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.e0, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.e0, 4, new Class[]{iub.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.P, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        ksb ksbVar2 = this.L;
        if (ksbVar2 != null) {
            arrayList.add(new swb(ksbVar2, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        ksb ksbVar3 = this.b0;
        if (ksbVar3 != null) {
            arrayList.add(new swb(ksbVar3, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            h41.b0(this).Q(R.raw.topics, 36, (chatFull == null || chatFull.linked_chat_id == 0) ? ul.U2(fg6.G(getMessagesController().n4.z1.f(), "ChannelTopicsForbidden", new Object[0])) : ul.U2(fg6.M0(2131752239, "ChannelTopicsDiscussionForbidden"))).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        long j = -this.w0;
        p54 p54Var = new p54(null);
        p54Var.a = j;
        p54Var.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        tp0 tp0Var = new tp0(this, view, (byte) 1);
        p54Var.c = z;
        p54Var.d = z2;
        p54Var.e = z3;
        p54Var.h = tp0Var;
        presentFragment(p54Var);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = xg4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        xl3 xl3Var = new xl3(j);
        xl3Var.setCurrentAccount(i);
        xl3Var.E2 = new uf(xl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(xl3Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        qh7.s1(this.currentAccount).Z2(j, j2, true, false, new ga2(this, (byte) 1));
    }

    public final /* synthetic */ void k0() {
        this.P0 = true;
        yt7 f = yt7.f(this.currentAccount);
        int i = qh7.w5;
        f.k(2, 2);
    }

    public final /* synthetic */ void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            qh7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new sa2(this, (byte) 2));
        }
        s0(false, true);
        pc0 pc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        pc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new sa2(this, (byte) 0));
    }

    public final void n0() {
        this.s.n(this.v0 != null, new ua2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    public final void o0() {
        tw3 tw3Var;
        String str;
        String str2;
        if (this.O0 || (tw3Var = this.w) == null) {
            return;
        }
        if (tw3Var.a.length() == 0) {
            Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
            }
            ul.B3(this.w);
            return;
        }
        this.O0 = true;
        byte b = 20;
        String str3 = "";
        if (this.D0 != null) {
            TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
            setbotinfo.bot = getMessagesController().q1(this.D0);
            byte b2 = 4;
            setbotinfo.flags |= 4;
            setbotinfo.lang_code = "";
            if (!this.D0.first_name.equals(this.w.getText().toString())) {
                setbotinfo.name = this.w.getText().toString();
                setbotinfo.flags |= 8;
            }
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                setbotinfo.about = this.F.getText().toString();
                setbotinfo.flags |= 1;
            }
            this.b = new wd(3, null, getParentActivity());
            this.b.setOnCancelListener(new ku0(this, getConnectionsManager().sendRequest(setbotinfo, new dm(this, setbotinfo, b)), b2));
            this.b.show();
            return;
        }
        if (!se2.T(this.x0) && (!this.K0 || this.F0)) {
            getMessagesController().R(getParentActivity(), this.w0, this, new ta2(this, (byte) 5), null);
            return;
        }
        if (this.y0 != null && se2.T(this.x0)) {
            TLRPC.ChatFull chatFull = this.y0;
            boolean z = chatFull.hidden_prehistory;
            boolean z2 = this.K0;
            if (z != z2) {
                chatFull.hidden_prehistory = z2;
                getMessagesController().q5(this.w0, this.K0);
            }
        }
        if (this.s.g()) {
            this.N0 = true;
            wd wdVar = new wd(3, null, getParentActivity());
            this.b = wdVar;
            wdVar.setOnCancelListener(new gt0(this, (byte) 6));
            this.b.show();
            return;
        }
        if (!this.x0.title.equals(this.w.getText().toString())) {
            getMessagesController().A(this.w0, this.w.getText().toString(), null);
        }
        TLRPC.ChatFull chatFull2 = this.y0;
        if (chatFull2 != null && (str = chatFull2.about) != null) {
            str3 = str;
        }
        EditTextBoldCursor editTextBoldCursor2 = this.F;
        if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
            qh7 messagesController = getMessagesController();
            long j = this.w0;
            String obj = this.F.getText().toString();
            TLRPC.ChatFull chatFull3 = this.y0;
            messagesController.getClass();
            TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
            tL_messages_editChatAbout.peer = messagesController.j1(-j);
            tL_messages_editChatAbout.about = obj;
            messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ua5(messagesController, chatFull3, obj, b), 64);
        }
        boolean z3 = this.F0;
        TLRPC.Chat chat = this.x0;
        boolean z4 = chat.forum;
        if (z3 != z4 || this.H0 != chat.forum_tabs || this.I0 != chat.forum_sidebar) {
            boolean z5 = this.H0 != chat.forum_tabs;
            boolean z6 = this.I0 != chat.forum_sidebar;
            boolean z7 = z3 != z4;
            getMessagesController().p5(this.w0, this.F0, this.H0, this.I0);
            if (this.F0 && !this.H0 && (z7 || z5)) {
                List fragmentStack = getParentLayout().getFragmentStack();
                for (int i = 0; i < fragmentStack.size(); i++) {
                    if ((fragmentStack.get(i) instanceof gw1) && ((gw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).a0(i);
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.w0);
                        fp5 parentLayout = getParentLayout();
                        HashSet hashSet = l7c.s1;
                        ((ActionBarLayout) parentLayout).b(i, l7c.F0(getMessagesController(), getMessagesStorage(), bundle));
                    }
                }
            }
            if (z5 || z6) {
                v0(z5);
            }
        }
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        tw3 tw3Var = this.w;
        if (tw3Var == null || !tw3Var.e) {
            return c0(z);
        }
        if (!z) {
            return false;
        }
        tw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0060, code lost:
    
        if (r1 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0127, code lost:
    
        if (java.lang.Math.max(r5 == null ? 0 : r5.participants_count, r1.participants_count) >= getMessagesController().n4.z1.f()) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0131, code lost:
    
        if (r1.linked_chat_id != 0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015b  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        TLRPC.Chat chat;
        long j = this.w0;
        long j2 = this.C0;
        boolean z = true;
        if (j == 0) {
            TLRPC.User X1 = j2 == 0 ? null : getMessagesController().X1(Long.valueOf(j2));
            this.D0 = X1;
            if (X1 == null) {
                TLRPC.User j0 = gk7.a0(this.currentAccount).j0(j2);
                this.D0 = j0;
                if (j0 != null) {
                    getMessagesController().j4(this.D0, true, false);
                    if (this.E0 == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j2));
                        ArrayList M0 = gk7.a0(this.currentAccount).M0(hashSet);
                        if (!M0.isEmpty()) {
                            this.E0 = (TLRPC.UserFull) M0.get(0);
                        }
                    }
                }
                return false;
            }
            chat = this.x0;
            uc0 uc0Var = this.r;
            if (chat == null) {
            }
            is5 is5Var = this.s;
            is5Var.a = this;
            is5Var.b = this;
            getNotificationCenter().b(this, 2);
            getNotificationCenter().b(this, yt7.A1);
            getNotificationCenter().b(this, yt7.d1);
            if (this.y0 != null) {
            }
            return super.onFragmentCreate();
        }
        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(this.w0));
        this.x0 = M02;
        if (M02 == null) {
            TLRPC.Chat Q = gk7.a0(this.currentAccount).Q(this.w0);
            this.x0 = Q;
            if (Q != null) {
                getMessagesController().b4(this.x0, true);
                if (this.y0 == null) {
                    TLRPC.ChatFull F0 = gk7.a0(this.currentAccount).F0(this.w0, se2.T(this.x0), new CountDownLatch(1), false, false, 0);
                    this.y0 = F0;
                }
            }
            return false;
        }
        chat = this.x0;
        uc0 uc0Var2 = this.r;
        if (chat == null) {
            this.z0 = TLRPC.TL_chatAdminRights.clone(chat.admin_rights);
            this.A0 = TLRPC.TL_chatBannedRights.clone(this.x0.banned_rights);
            this.B0 = TLRPC.TL_chatBannedRights.clone(this.x0.default_banned_rights);
            uc0Var2.j(5L, this.x0.title, null, null);
            this.J0 = se2.T(this.x0) && !this.x0.megagroup;
            TLRPC.Chat chat2 = this.x0;
            boolean z2 = chat2.forum;
            this.F0 = z2;
            this.H0 = chat2.forum_tabs;
            this.I0 = chat2.forum_sidebar;
            if (j2 == 0) {
                if (!z2) {
                    TLRPC.ChatFull chatFull = this.y0;
                }
                TLRPC.ChatFull chatFull2 = this.y0;
                if (chatFull2 != null) {
                }
                this.G0 = z;
                getNotificationCenter().b(this, yt7.V);
                getNotificationCenter().b(this, yt7.w5);
                getNotificationCenter().b(this, yt7.c5);
                getNotificationCenter().b(this, yt7.P3);
            }
            z = false;
            this.G0 = z;
            getNotificationCenter().b(this, yt7.V);
            getNotificationCenter().b(this, yt7.w5);
            getNotificationCenter().b(this, yt7.c5);
            getNotificationCenter().b(this, yt7.P3);
        } else {
            uc0Var2.j(5L, this.D0.first_name, null, null);
            this.J0 = false;
            this.F0 = false;
            this.H0 = false;
            this.I0 = false;
            this.G0 = false;
            getNotificationCenter().b(this, yt7.G0);
            if (this.D0.bot) {
                getNotificationCenter().b(this, yt7.F3);
            }
        }
        is5 is5Var2 = this.s;
        is5Var2.a = this;
        is5Var2.b = this;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yt7.A1);
        getNotificationCenter().b(this, yt7.d1);
        if (this.y0 != null) {
            m0();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        is5 is5Var = this.s;
        if (is5Var != null) {
            is5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, yt7.V);
            getNotificationCenter().n(this, yt7.w5);
            getNotificationCenter().n(this, yt7.c5);
            getNotificationCenter().n(this, yt7.P3);
        } else {
            getNotificationCenter().n(this, yt7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, yt7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.A1);
        getNotificationCenter().n(this, yt7.d1);
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            tw3Var.q();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.Q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jm) obj).n(null);
        }
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            tw3Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.s.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.s.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            tw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        ul.X2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                qwb.l(editTextBoldCursor, 30, svb.G6, null);
            }
            pc0 pc0Var = this.e;
            if (pc0Var != null) {
                pc0Var.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0() {
        TLRPC.FileLocation fileLocation;
        boolean z;
        sr5 m;
        if (this.e == null || this.P0) {
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
        TLRPC.User X1 = this.C0 == 0 ? null : getMessagesController().X1(Long.valueOf(this.C0));
        if (M0 == null && X1 == null) {
            return;
        }
        this.D0 = X1;
        this.x0 = M0;
        if (X1 != null) {
            TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
            if (userProfilePhoto != null) {
                fileLocation = userProfilePhoto.photo_small;
                this.v0 = fileLocation;
                m = sr5.m(this.currentAccount, 1, X1);
                this.e.g(X1, this.r);
                if (m != null) {
                    z = true;
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        } else {
            TLRPC.ChatPhoto chatPhoto = M0.photo;
            if (chatPhoto != null) {
                TLRPC.FileLocation fileLocation2 = chatPhoto.photo_small;
                X1 = M0;
                fileLocation = fileLocation2;
                this.v0 = fileLocation;
                m = sr5.m(this.currentAccount, 1, X1);
                this.e.g(X1, this.r);
                if (m != null) {
                }
                z = false;
            }
            this.e.setImageDrawable(this.r);
            z = false;
        }
        if (this.c0 != null) {
            if (z || this.s.g()) {
                this.c0.o(R.drawable.msg_addphoto, fg6.M0(2131752171, "ChatSetNewPhoto"), true);
            } else {
                this.c0.o(R.drawable.msg_addphoto, fg6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
            }
            if (this.S0 == null) {
                this.S0 = new d99(R.raw.camera_outline, ul.M(50.0f), ul.M(50.0f), false, null);
            }
            this.c0.e.setTranslationX(-ul.M(8.0f));
            this.c0.e.setAnimation(this.S0);
        }
        if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().s();
        }
        if (this.a0 != null && getMessagesController().n4.N2.f && se2.V(this.x0)) {
            this.a0.setVisibility(0);
        }
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        jm m;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            this.K0 = !se2.T(chat) || this.y0.hidden_prehistory;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && se2.V(chat2)) {
                TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
                if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(uic.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                m = jm.l(uic.t0, jm.f(), tL_availableReaction.activate_animation);
                            }
                        } else {
                            m = reaction2 instanceof TLRPC.TL_reactionCustomEmoji ? jm.m(uic.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, jm.f()) : null;
                        }
                        if (m != null) {
                            arrayList2.add(m);
                            m.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = yw6.d0(uic.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            jm l = jm.l(uic.t0, jm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.N2.f && se2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        d0();
    }

    public final void r0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        TL_bots.BotInfo botInfo2;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                this.D0 = j == 0 ? null : getMessagesController().X1(Long.valueOf(j));
            }
            ksb ksbVar = this.o0;
            if (ksbVar != null) {
                ksbVar.h(45, this.E0 == null, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    this.o0.w(userFull2.starref_program == null ? fg6.M0(2131754330, null) : String.format(Locale.US, "%.1f%%", Float.valueOf(r6.commission_permille / 10.0f)), false);
                }
            }
            ksb ksbVar2 = this.u0;
            if (ksbVar2 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                ksbVar2.setVisibility((userFull3 == null || (botInfo2 = userFull3.bot_info) == null || botInfo2.verifier_settings == null) ? 8 : 0);
            }
            atb atbVar = this.t0;
            if (atbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                atbVar.setVisibility((userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) ? 8 : 0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        is5 is5Var = this.s;
        if (is5Var != null) {
            is5Var.f = bundle.getString("path");
        }
    }

    public final void s0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.n;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.n.setVisibility(0);
                this.f.setAlpha(1.0f);
                this.f.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.n.setVisibility(4);
            this.f.setAlpha(0.0f);
            this.f.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h = animatorSet2;
        RadialProgressView radialProgressView2 = this.n;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            RadialProgressView radialProgressView3 = this.n;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.f, (Property<e91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.f, (Property<e91, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new a8((byte) 16, (Object) this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        is5 is5Var = this.s;
        if (is5Var != null && (str = is5Var.f) != null) {
            bundle.putString("path", str);
        }
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            String obj = tw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        ksb ksbVar;
        ksb ksbVar2;
        qa8 qa8Var;
        int w0;
        ArrayList<Integer> arrayList;
        z98 z98Var = this.M;
        if (z98Var != null) {
            TLRPC.Chat chat = this.x0;
            ksb ksbVar3 = this.O;
            boolean z = (ksbVar3 != null && ksbVar3.getVisibility() == 0) || ((ksbVar = this.R) != null && ksbVar.getVisibility() == 0) || ((se2.n0(this.x0) && se2.N(this.x0)) || ((ksbVar2 = this.N) != null && ksbVar2.getVisibility() == 0));
            Paint paint = z98Var.n;
            int i = z98Var.a;
            nvb nvbVar = z98Var.d;
            if (chat != null) {
                z98Var.w = z;
                z98Var.r = new hsb(yx3.m(chat.title, svb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ul.o());
                qa8 qa8Var2 = z98Var.x;
                if (qa8Var2 != null) {
                    qa8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i2 = qa8.j;
                    int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
                    qa8Var = new qa8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
                    z98Var.x = qa8Var;
                } else {
                    if (se2.I(chat) >= 0) {
                        qa8 c = qa8.c(i, se2.I(chat));
                        c.a = ul.M(11.0f);
                        c.d();
                        qa8Var = c;
                    } else {
                        qa8Var = null;
                    }
                    z98Var.x = qa8Var;
                }
                if (qa8Var != null) {
                    qa8Var.e(z98Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
                    int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
                    if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
                    int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
                    z98Var.r.m(i4);
                    paint.setColor(svb.r1(0.1f, i4));
                    qa8 qa8Var3 = new qa8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
                    qa8Var3.a = ul.M(11.0f);
                    qa8Var3.d();
                    z98Var.y = qa8Var3;
                    qa8Var3.e(z98Var);
                    return;
                }
                int F = se2.F(chat);
                if (F < 7) {
                    int i5 = svb.r8[F];
                    z98Var.s = i5;
                    w0 = svb.w0(i5, nvbVar);
                } else {
                    hh7 hh7Var = qh7.s1(uic.t0).H3;
                    gh7 d = hh7Var != null ? hh7Var.d(F) : null;
                    if (d != null) {
                        z98Var.s = -1;
                        w0 = d.f();
                    } else {
                        int i6 = svb.r8[0];
                        z98Var.s = i6;
                        w0 = svb.w0(i6, nvbVar);
                    }
                }
                z98Var.r.m(w0);
                paint.setColor(svb.r1(0.1f, w0));
                qa8 a = qa8.a(i, F);
                a.a = ul.M(11.0f);
                a.d();
                z98Var.y = a;
                a.e(z98Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        TLRPC.ChatFull chatFull;
        String str2;
        int i6;
        String M0;
        ksb ksbVar;
        ksb ksbVar2;
        ksb ksbVar3;
        ksb ksbVar4;
        String str3;
        int i7;
        ksb ksbVar5;
        ksb ksbVar6;
        ksb ksbVar7;
        ksb ksbVar8;
        ksb ksbVar9;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = se2.t0(this.x0);
        atb atbVar = this.Q;
        if (atbVar != null) {
            atbVar.setVisibility((this.J != null || ((ksbVar7 = this.K) != null && ksbVar7.getVisibility() == 0) || (((ksbVar8 = this.O) != null && ksbVar8.getVisibility() == 0) || ((ksbVar9 = this.I) != null && ksbVar9.getVisibility() == 0))) ? 0 : 8);
        }
        ksb ksbVar10 = this.Z;
        if (ksbVar10 != null) {
            ksbVar10.setVisibility(se2.T(this.x0) ? 0 : 8);
        }
        ksb ksbVar11 = this.K;
        if (ksbVar11 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 == null || (!this.J0 && chatFull2.linked_chat_id == 0)) {
                ksbVar11.setVisibility(8);
            } else {
                ksbVar11.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(fg6.M0(2131751347, "Discussion"), fg6.M0(2131751339, "DiscussionInfoShort"), false, R.drawable.msg_discuss, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = se2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        ksb ksbVar12 = this.K;
                        if (isEmpty) {
                            ksbVar12.u(fg6.M0(2131751347, "Discussion"), M03.title, false, R.drawable.msg_discuss, true);
                        } else {
                            ksbVar12.u(fg6.M0(2131751347, "Discussion"), f10.i("@", K), false, R.drawable.msg_discuss, true);
                        }
                    } else {
                        String K2 = se2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        ksb ksbVar13 = this.K;
                        if (isEmpty2) {
                            String M04 = fg6.M0(2131748627, "LinkedChannel");
                            String str4 = M03.title;
                            ksb ksbVar14 = this.R;
                            ksbVar13.u(M04, str4, false, R.drawable.msg_channel, ksbVar14 != null && ksbVar14.getVisibility() == 0);
                        } else {
                            String M05 = fg6.M0(2131748627, "LinkedChannel");
                            String i8 = f10.i("@", K2);
                            ksb ksbVar15 = this.R;
                            ksbVar13.u(M05, i8, false, R.drawable.msg_channel, ksbVar15 != null && ksbVar15.getVisibility() == 0);
                        }
                    }
                }
            }
        }
        ksb ksbVar16 = this.I;
        if (ksbVar16 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 == null || !chatFull3.can_set_location) {
                ksbVar16.setVisibility(8);
            } else {
                ksbVar16.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z4 = channelLocation instanceof TLRPC.TL_channelLocation;
                ksb ksbVar17 = this.I;
                if (z4) {
                    ksbVar17.q(fg6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    ksbVar17.q(fg6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 == null || !(chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                boolean z5 = this.x0.noforwards;
                if (this.J0) {
                    if (t0) {
                        str3 = "TypePublic";
                        i7 = 2131743517;
                    } else if (z5) {
                        str3 = "TypePrivateRestrictedForwards";
                        i7 = 2131743518;
                    } else {
                        str3 = "TypePrivate";
                        i7 = 2131743521;
                    }
                    M0 = fg6.M0(i7, str3);
                } else {
                    if (t0) {
                        str2 = "TypePublicGroup";
                        i6 = 2131743516;
                    } else if (z5) {
                        str2 = "TypePrivateGroupRestrictedForwards";
                        i6 = 2131743519;
                    } else {
                        str2 = "TypePrivateGroup";
                        i6 = 2131743520;
                    }
                    M0 = fg6.M0(i6, str2);
                }
                String str5 = M0;
                boolean z6 = this.J0;
                ksb ksbVar18 = this.J;
                if (z6) {
                    String M06 = fg6.M0(2131752235, "ChannelType");
                    ksb ksbVar19 = this.O;
                    ksbVar18.u(M06, str5, false, R.drawable.msg_channel, (ksbVar19 != null && ksbVar19.getVisibility() == 0) || ((ksbVar3 = this.K) != null && ksbVar3.getVisibility() == 0) || ((ksbVar4 = this.R) != null && ksbVar4.getVisibility() == 0));
                } else {
                    String M07 = fg6.M0(2131749139, "GroupType");
                    ksb ksbVar20 = this.O;
                    ksbVar18.u(M07, str5, false, R.drawable.msg_groups, (ksbVar20 != null && ksbVar20.getVisibility() == 0) || ((ksbVar = this.K) != null && ksbVar.getVisibility() == 0) || ((ksbVar2 = this.R) != null && ksbVar2.getVisibility() == 0));
                }
            } else {
                String M08 = !t0 ? fg6.M0(2131743526, "TypeLocationGroupEdit") : String.format(f10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), se2.K(this.x0, false));
                ksb ksbVar21 = this.J;
                String M09 = fg6.M0(2131743527, "TypeLocationGroup");
                ksb ksbVar22 = this.O;
                ksbVar21.u(M09, M08, false, R.drawable.msg_channel, (ksbVar22 != null && ksbVar22.getVisibility() == 0) || ((ksbVar5 = this.K) != null && ksbVar5.getVisibility() == 0) || ((ksbVar6 = this.R) != null && ksbVar6.getVisibility() == 0));
            }
        }
        byte b = 2;
        if (this.O != null) {
            if (!this.K0 || this.F0) {
                str = "ChatHistoryVisible";
                i5 = 2131752186;
            } else {
                str = "ChatHistoryHidden";
                i5 = 2131752190;
            }
            this.O.u(fg6.M0(2131752187, "ChatHistoryShort"), fg6.M0(i5, str), z2, R.drawable.msg_discuss, this.R != null);
            this.O.setEnabled(!this.F0);
            boolean z7 = (this.F0 || t0 || ((chatFull = this.y0) != null && (chatFull.linked_chat_id != 0 || (chatFull.location instanceof TLRPC.TL_channelLocation)))) ? false : true;
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.O.getAlpha() <= 0.0f && !z7) {
                this.O.setVisibility(8);
                t0();
            } else if (this.O.getVisibility() != 0 || this.O.getAlpha() < 1.0f || !z7) {
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                boolean z8 = false;
                while (i9 < this.G.getChildCount()) {
                    LinearLayout linearLayout = this.G;
                    if (z8) {
                        arrayList.add(linearLayout.getChildAt(i9));
                    } else if (linearLayout.getChildAt(i9) == this.O) {
                        z8 = true;
                    }
                    i9++;
                    z8 = z8;
                }
                int i10 = 0;
                boolean z9 = false;
                while (i10 < this.x.getChildCount()) {
                    u1 u1Var = this.x;
                    if (z9) {
                        arrayList.add(u1Var.getChildAt(i10));
                    } else if (u1Var.getChildAt(i10) == this.G) {
                        z9 = true;
                    }
                    i10++;
                    z9 = z9;
                }
                if (this.O.getVisibility() != 0) {
                    this.O.setAlpha(0.0f);
                    this.O.setTranslationY((-r5.getHeight()) / 2.0f);
                }
                this.O.setVisibility(0);
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((View) arrayList.get(i11)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                }
                ksb ksbVar23 = this.O;
                if (z2) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ksbVar23.getAlpha(), z7 ? 1.0f : 0.0f);
                    this.T0 = ofFloat;
                    ofFloat.addUpdateListener(new zk(this, arrayList, (byte) 9));
                    this.T0.addListener(new ix(this, z7, arrayList, b));
                    this.T0.setDuration(320L);
                    this.T0.setInterpolator(n63.h);
                    this.T0.start();
                } else {
                    ksbVar23.setAlpha(z7 ? 1.0f : 0.0f);
                    this.O.setTranslationY(((-r5.getHeight()) / 2.0f) * (z7 ? 0.0f : 1.0f));
                    this.O.setScaleY(((z7 ? 1.0f : 0.0f) * 0.8f) + 0.2f);
                    this.O.setVisibility(z7 ? 0 : 8);
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ((View) arrayList.get(i12)).setTranslationY(0.0f);
                    }
                    this.T0 = null;
                }
            }
        }
        if (this.U != null) {
            if (this.y0 != null) {
                ksb ksbVar24 = this.V;
                if (ksbVar24 != null) {
                    if (ksbVar24.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, n0f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    this.V.setVisibility(this.y0.requests_pending > 0 ? i : 8);
                } else {
                    i = 0;
                }
                if (!this.J0 || se2.Y(this.x0)) {
                    boolean T = se2.T(this.x0);
                    ksb ksbVar25 = this.U;
                    if (T) {
                        CharSequence M010 = fg6.M0(2131752342, "ChannelMembers");
                        Object[] objArr = new Object[1];
                        objArr[i] = Integer.valueOf(this.y0.participants_count);
                        ksbVar25.u(M010, String.format("%d", objArr), false, R.drawable.msg_groups, true);
                    } else {
                        CharSequence M011 = fg6.M0(2131752342, "ChannelMembers");
                        Object[] objArr2 = new Object[1];
                        objArr2[i] = Integer.valueOf(this.y0.participants.participants.size());
                        ksbVar25.u(M011, String.format("%d", objArr2), false, R.drawable.msg_groups, this.V.getVisibility() == 0 ? 1 : i);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (!chat.gigagroup || se2.Y(chat)) {
                        int i13 = this.F0 ? 16 : 15;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i14 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i14++;
                            }
                            i2 = wh2.o0(tL_chatBannedRights) + i14;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.x0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i2++;
                            }
                            if (this.F0 && !tL_chatBannedRights2.manage_topics) {
                                i2++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i2++;
                            }
                            i3 = i13;
                        } else {
                            i2 = i13;
                            i3 = i2;
                        }
                        ksb ksbVar26 = this.Y;
                        String M012 = fg6.M0(2131752296, null);
                        Integer valueOf = Integer.valueOf(i2);
                        Integer valueOf2 = Integer.valueOf(i3);
                        Object[] objArr3 = new Object[2];
                        objArr3[i] = valueOf;
                        objArr3[1] = valueOf2;
                        ksbVar26.u(M012, String.format("%d/%d", objArr3), z2, R.drawable.msg_permissions, true);
                        z3 = z2;
                    } else {
                        ksb ksbVar27 = this.Y;
                        CharSequence M013 = fg6.M0(2131752420, null);
                        TLRPC.ChatFull chatFull5 = this.y0;
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                        CharSequence format = String.format("%d", objArr4);
                        ksb ksbVar28 = this.Z;
                        ksbVar27.u(M013, format, false, R.drawable.msg_user_remove, (ksbVar28 == null || ksbVar28.getVisibility() != 0) ? i : 1);
                        z3 = z2;
                    }
                    ksb ksbVar29 = this.V;
                    if (ksbVar29 != null) {
                        CharSequence M014 = fg6.M0(2131748379, "MemberRequests");
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format2 = String.format("%d", objArr5);
                        ksb ksbVar30 = this.Z;
                        ksbVar29.u(M014, format2, false, R.drawable.msg_requests, (ksbVar30 == null || ksbVar30.getVisibility() != 0) ? i : 1);
                    }
                } else {
                    ksb ksbVar31 = this.U;
                    String M015 = fg6.M0(2131752248, "ChannelSubscribers");
                    Object[] objArr6 = new Object[1];
                    objArr6[i] = Integer.valueOf(this.y0.participants_count);
                    ksbVar31.u(M015, String.format("%d", objArr6), false, R.drawable.msg_groups, true);
                    ksb ksbVar32 = this.Y;
                    CharSequence M016 = fg6.M0(2131752420, null);
                    TLRPC.ChatFull chatFull6 = this.y0;
                    Object[] objArr7 = new Object[1];
                    objArr7[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                    CharSequence format3 = String.format("%d", objArr7);
                    ksb ksbVar33 = this.Z;
                    ksbVar32.u(M016, format3, false, R.drawable.msg_user_remove, (ksbVar33 == null || ksbVar33.getVisibility() != 0) ? i : 1);
                    z3 = z2;
                }
                ksb ksbVar34 = this.X;
                String M017 = fg6.M0(2131752485, "ChannelAdministrators");
                boolean T2 = se2.T(this.x0);
                TLRPC.ChatFull chatFull7 = this.y0;
                if (T2) {
                    i4 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i4 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i15 = i;
                    int i16 = i15;
                    while (i15 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.y0.participants.participants.get(i15);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i16++;
                        }
                        i15++;
                    }
                    i4 = i16;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i4);
                ksbVar34.u(M017, String.format("%d", objArr8), false, R.drawable.msg_admins, true);
            } else {
                z3 = z2;
                i = 0;
                if (!this.J0 || se2.Y(this.x0)) {
                    ksb ksbVar35 = this.U;
                    String M018 = fg6.M0(2131752342, "ChannelMembers");
                    ksb ksbVar36 = this.Z;
                    ksbVar35.o(R.drawable.msg_groups, M018, ksbVar36 != null && ksbVar36.getVisibility() == 0);
                    boolean z10 = this.x0.gigagroup;
                    ksb ksbVar37 = this.Y;
                    if (z10) {
                        String M019 = fg6.M0(2131752420, null);
                        ksb ksbVar38 = this.Z;
                        ksbVar37.o(R.drawable.msg_chats_remove, M019, ksbVar38 != null && ksbVar38.getVisibility() == 0);
                    } else {
                        ksbVar37.o(R.drawable.msg_permissions, fg6.M0(2131752296, null), true);
                    }
                } else {
                    this.U.o(R.drawable.msg_groups, fg6.M0(2131752248, "ChannelSubscribers"), true);
                    ksb ksbVar39 = this.Y;
                    String M020 = fg6.M0(2131752420, null);
                    ksb ksbVar40 = this.Z;
                    ksbVar39.o(R.drawable.msg_chats_remove, M020, ksbVar40 != null && ksbVar40.getVisibility() == 0);
                }
                this.X.o(R.drawable.msg_admins, fg6.M0(2131752485, "ChannelAdministrators"), true);
            }
            this.P.setVisibility(se2.w(1, this.x0) ? i : 8);
            x0(z3);
            if (this.y0 == null || !se2.y(3, this.x0) || (t0 && this.x0.creator)) {
                this.W.setVisibility(8);
            } else {
                int i17 = this.y0.invitesCount;
                ksb ksbVar41 = this.W;
                if (i17 > 0) {
                    ksbVar41.u(fg6.M0(2131748887, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, R.drawable.msg_link2, true);
                } else {
                    ksbVar41.u(fg6.M0(2131748887, "InviteLinks"), "1", false, R.drawable.msg_link2, true);
                }
            }
        }
        if (this.L != null) {
            y0(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        xl3 xl3Var;
        pk3 pk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof gw1) {
                    gw1 gw1Var = (gw1) fragmentStack.get(i);
                    if (gw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(gw1Var, false);
                        gw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, gw1Var)) {
                            yt7.e().j(gw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new l7c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof l7c)) {
                    l7c l7cVar = (l7c) fragmentStack.get(i);
                    if (l7cVar.f() != null && l7cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(l7cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof xl3) && (xl3Var = (xl3) fragmentStack.get(i)) != null && (pk3Var = xl3Var.H3) != null && pk3Var.c()) {
                    xl3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void w0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() <= 1) {
            this.l0.u(fg6.M0(2131752979, null), "t.me/" + this.D0.username, false, R.drawable.msg_link2, true);
            return;
        }
        ArrayList<TLRPC.TL_username> arrayList = this.D0.usernames;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.TL_username tL_username = arrayList.get(i2);
            i2++;
            if (tL_username.active) {
                i++;
            }
        }
        this.l0.u(fg6.M0(2131752978, null), fg6.a0(null, null, 2131752977, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, R.drawable.msg_link2, true);
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        int i;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = se2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions == null || (chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            String M0 = fg6.M0(2131746054, null);
            if (N0 == null || !N0.paid_reactions_available) {
                str = M0;
                this.P.u(fg6.M0(2131746062, null), str, z, R.drawable.msg_reactions2, true);
            }
            str2 = "1";
        } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
            int i2 = 0;
            for (0; i < tL_chatReactionsSome.reactions.size(); i + 1) {
                TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i);
                if (reaction instanceof TLRPC.TL_reactionEmoji) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                    if (tL_availableReaction != null) {
                        if (tL_availableReaction.inactive) {
                        }
                        i2++;
                    }
                } else {
                    i = reaction instanceof TLRPC.TL_reactionCustomEmoji ? 0 : i + 1;
                    i2++;
                }
            }
            if (V) {
                if (N0 != null && N0.paid_reactions_available) {
                    i2++;
                }
                str2 = i2 == 0 ? fg6.M0(2131746054, null) : String.valueOf(i2);
            } else {
                int min = Math.min(getMediaDataController().n.size(), i2);
                str2 = min == 0 ? fg6.M0(2131746054, null) : fg6.a0(null, null, 2131746059, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
            }
        } else {
            str2 = fg6.M0(2131746061, null);
        }
        str = str2;
        this.P.u(fg6.M0(2131746062, null), str, z, R.drawable.msg_reactions2, true);
    }

    @Override // hs5
    public final boolean y() {
        return false;
    }

    public final void y0(Long l) {
        TLRPC.Chat chat = this.x0;
        if (chat == null || this.L == null) {
            return;
        }
        long j = 0;
        if (!(l != null ? l.longValue() >= 0 : chat.broadcast_messages_allowed)) {
            this.L.u(fg6.M0(2131746771, null), fg6.M0(2131746761, null), false, R.drawable.msg_markunread, true);
            return;
        }
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
        if (l != null) {
            j = l.longValue();
        } else if (M0 != null) {
            j = M0.send_paid_messages_stars;
        }
        this.L.u(fg6.M0(2131746771, null), c7b.b1(false, fg6.a0(null, null, 2131746745, Long.valueOf(j)), 0.66f, null), false, R.drawable.msg_markunread, true);
    }

    @Override // hs5
    public final void U() {
    }
}
