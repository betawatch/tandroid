// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zs8 extends e6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public zs8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, te] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // e6
    public final void b(int i) {
        long j;
        ?? r6;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ofa ofaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                as8 as8Var = profileActivity.R;
                if (as8Var == null || (ofaVar = as8Var.z0) == null || !ofaVar.s0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.c4();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.n3(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                w8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b2.id);
                bundle.putBoolean("addContact", true);
                pt2 pt2Var = new pt2(bundle, profileActivity.D0);
                pt2Var.S = new wr8(profileActivity, b2);
                profileActivity.presentFragment(pt2Var);
                return;
            }
            if (i == 3) {
                Bundle l = vd4.l(3, "onlySelect", "dialogsType", true);
                l.putString("selectAlertString", md6.M0(2131745153, null));
                l.putString("selectAlertStringGroup", md6.M0(2131745154, null));
                dk3 dk3Var = new dk3(l);
                dk3Var.H2 = profileActivity;
                profileActivity.presentFragment(dk3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new pt2(bundle2, profileActivity.D0));
                return;
            }
            byte b3 = 18;
            if (i == 5) {
                w8d b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b22 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = md6.M0(2131751475, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131754056, null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new n78(this, b22, b3));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                profileActivity.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, profileActivity.D0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.h3(false);
                return;
            }
            if (i == 45) {
                profileActivity.h3(true);
                return;
            }
            final byte b4 = 0;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i10 = ((e) profileActivity).currentAccount;
                    new gn8(profileActivity, parentActivity, i10, false, 41, false, null).show();
                    return;
                }
                ave aveVar = profileActivity.D0;
                xs8 xs8Var = new xs8(this, b4);
                Pattern pattern = sk.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    ny0 g = s98.g(1, null, context, false);
                    ay0 ay0Var = g.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    p39 p39Var = new p39(context);
                    linearLayout.addView(p39Var, f2i.t(jq7.u1, jq7.u1, 17, 0, 21, 0, 11));
                    p39Var.f(R.raw.raised_hand, jq7.u1, jq7.u1, null);
                    p39Var.setAutoRepeat(false);
                    p39Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(pm.o());
                    textView2.setGravity(17);
                    textView2.setText(md6.M0(2131751345, null));
                    textView2.setTextSize(1, 20.0f);
                    int i11 = eve.A6;
                    fwe.X(textView2, i11, aveVar);
                    linearLayout.addView(textView2, f2i.t(-1, -2, 17, 20, 0, 20, 14));
                    hn8 hn8Var = new hn8(context, aveVar);
                    hn8Var.a.l(md6.M0(2131751344, null), false);
                    hn8Var.b.setText(md6.M0(2131751341, null));
                    hn8Var.d.setVisibility(8);
                    ImageView imageView = hn8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    fwe.s(imageView, i11, aveVar, mode);
                    linearLayout.addView(hn8Var, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    hn8 hn8Var2 = new hn8(context, aveVar);
                    hn8Var2.a.l(md6.M0(2131751343, null), false);
                    hn8Var2.b.setText(md6.M0(2131751340, null));
                    hn8Var2.d.setVisibility(8);
                    ImageView imageView2 = hn8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    fwe.s(imageView2, i11, aveVar, mode);
                    linearLayout.addView(hn8Var2, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    hn8 hn8Var3 = new hn8(context, aveVar);
                    hn8Var3.a.l(md6.M0(2131751342, null), false);
                    hn8Var3.b.setText(md6.M0(2131751339, null));
                    hn8Var3.d.setVisibility(8);
                    ImageView imageView3 = hn8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    fwe.s(imageView3, i11, aveVar, mode);
                    linearLayout.addView(hn8Var3, f2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    e61 e61Var = new e61(aveVar, context, true);
                    e61Var.setOnClickListener(new s(zArr, ay0Var, (byte) 16));
                    e61Var.f();
                    e61Var.i(md6.M0(2131751346, null), false, true);
                    linearLayout.addView(e61Var, f2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    g.Q = linearLayout;
                    g.show();
                    g.m(new he2(zArr, xs8Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().w5(profileActivity.h1, 0, false, new bo2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = md6.J0(1, "DeleteTopics");
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = J0;
                i9 = ((e) profileActivity).currentAccount;
                xvb g2 = rd7.w1(i9).m4.g(profileActivity.i1, profileActivity.j1);
                bfVar2.X = md6.a0("DeleteSelectedTopic", null, 2131751421, g2 == null ? "topic" : g2.title);
                alertDialog$Builder2.j(md6.M0(2131751521, null), new te(this) { // from class: ys8
                    public final /* synthetic */ zs8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // te
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void r(bf bfVar3, int i12) {
                        hm5 hm5Var;
                        hm5 hm5Var2;
                        hm5 hm5Var3;
                        hm5 hm5Var4;
                        int i13;
                        int i14;
                        boolean z;
                        ad7 ad7Var;
                        TLRPC.Photo photo;
                        byte b5 = b4;
                        zs8 zs8Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = zs8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                hm5Var = ((e) profileActivity2).parentLayout;
                                if (hm5Var != null) {
                                    hm5Var2 = ((e) profileActivity2).parentLayout;
                                    if (hm5Var2.getFragmentStack() != null) {
                                        for (int i15 = 0; i15 < hm5Var3.getFragmentStack().size(); i15++) {
                                            hm5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) hm5Var4.getFragmentStack().get(i15);
                                            if ((eVar instanceof ku1) && ((ku1) eVar).b() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new d41(r21.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, md6.J0(1, "TopicsDeleted")).j();
                                }
                                bfVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = zs8Var.b;
                                i13 = ((e) profileActivity3).currentAccount;
                                if (rd7.w1(i13).B2()) {
                                    i14 = ((e) profileActivity3).currentAccount;
                                    kzg.b(i14);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = zs8Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                x8d x8dVar = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.E5 && F != null && x8dVar != null && (photo = x8dVar.fallback_photo) != null && photo.id == F.id) {
                                        x8dVar.fallback_photo = null;
                                        x8dVar.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().r2(x8dVar, true);
                                        profileActivity4.B4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.Q3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new v9d();
                                            qnc y = sc4.y(F2.sizes, 90, false, null, false);
                                            qnc y2 = sc4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new w9d();
                                        }
                                        profileActivity4.getMessagesController().k0(null);
                                    } else {
                                        h3c h3cVar = new h3c((byte) 0);
                                        h3cVar.id = F.id;
                                        h3cVar.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        h3cVar.file_reference = bArr;
                                        if (bArr == null) {
                                            h3cVar.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().k0(h3cVar);
                                        hg7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new ke7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    ja5 ja5Var = profileActivity4.r0;
                                    ArrayList arrayList2 = ja5Var.b1;
                                    ArrayList arrayList3 = ja5Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (ad7Var = ja5Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            ja5Var.Y0.remove(realPosition);
                                            ja5Var.X0.remove(realPosition);
                                            ja5Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            ja5Var.c1.remove(realPosition);
                                            ja5Var.d1.remove(realPosition);
                                            ja5Var.e1.remove(realPosition);
                                            ja5Var.h1.delete(realPosition);
                                            ja5Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                ja5Var.T0 = (vo5) arrayList2.get(0);
                                                ja5Var.U0 = null;
                                                ja5Var.V0 = null;
                                            }
                                            ja5Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            ad7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.r0.getRealCount() <= 0) {
                                        profileActivity4.r0.setVisibility(8);
                                        profileActivity4.i0.setForegroundAlpha(1.0f);
                                        profileActivity4.b0.setVisibility(0);
                                        profileActivity4.L0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), q33.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.D6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                    }
                                    profileActivity4.s2 = (pm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || pm.E1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    ja5 ja5Var2 = profileActivity4.r0;
                                    ja5Var2.L0 = true;
                                    ja5Var2.O0 = profileActivity4.O2;
                                    ja5Var2.u1 = null;
                                    ja5Var2.v1 = null;
                                    ja5Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    jq7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i16 = rd7.A5;
                                    notificationCenter.k(2, Integer.valueOf(rd7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(md6.M0(2131752532, null), new r28((byte) 15));
                bfVar2.show();
                TextView textView3 = (TextView) bfVar2.d(-1);
                if (textView3 != null) {
                    fwe.X(textView3, eve.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                ic9.B0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(a5f.l0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                b92 b92Var = new b92(bundle3);
                nlb nlbVar = profileActivity.y2;
                if (nlbVar != null) {
                    b92Var.y0(nlbVar);
                } else {
                    b92Var.z0(profileActivity.z2);
                }
                profileActivity.presentFragment(b92Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                w8d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b23 != null) {
                    Bundle l2 = vd4.l(2, "onlySelect", "dialogsType", true);
                    l2.putBoolean("resetDelegate", false);
                    l2.putBoolean("closeFragment", false);
                    dk3 dk3Var2 = new dk3(l2);
                    dk3Var2.H2 = new k78((Object) this, (Object) b23, (Object) dk3Var2, (byte) 3);
                    profileActivity.presentFragment(dk3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.s3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.H2 != null) {
                        j = pth.E(r0.id);
                    } else {
                        j = profileActivity.h1;
                        if (j == 0) {
                            long j3 = profileActivity.i1;
                            if (j3 == 0) {
                                return;
                            } else {
                                j = -j3;
                            }
                        }
                    }
                    ut6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = ut6.X1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            }
            if (i == 15 || i == 16) {
                profileActivity.o3(i == 16);
                return;
            }
            if (i == 17) {
                Bundle bundle4 = new Bundle();
                bundle4.putLong("chat_id", profileActivity.i1);
                bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                bundle4.putBoolean("open_search", true);
                nf2 nf2Var = new nf2(bundle4);
                nf2Var.J0(profileActivity.y2);
                profileActivity.presentFragment(nf2Var);
                return;
            }
            if (i == 18) {
                profileActivity.v3();
                return;
            }
            if (i == 19) {
                profileActivity.presentFragment(tza.k0(false, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))));
                return;
            }
            if (i == 22) {
                profileActivity.z3();
                return;
            }
            if (i == 38) {
                profileActivity.p3();
                return;
            }
            if (i == 48) {
                b3g b3gVar = new b3g(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                b3gVar.j0 = true;
                profileActivity.presentFragment(b3gVar);
                return;
            }
            if (i == 39) {
                Bundle h = s98.h(2, TeXSymbolParser.TYPE_ATTR);
                h.putLong("dialog_id", -profileActivity.i1);
                do6 do6Var = new do6(h, null);
                do6Var.c = profileActivity.y2;
                profileActivity.presentFragment(do6Var);
                return;
            }
            if (i == 20) {
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M02 = md6.M0(2131754031, null);
                bf bfVar3 = alertDialog$Builder3.a;
                bfVar3.V = M02;
                bfVar3.X = md6.M0(2131754032, null);
                alertDialog$Builder3.j(md6.M0(2131744323, null), new te(this) { // from class: ys8
                    public final /* synthetic */ zs8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // te
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void r(bf bfVar32, int i12) {
                        hm5 hm5Var;
                        hm5 hm5Var2;
                        hm5 hm5Var3;
                        hm5 hm5Var4;
                        int i13;
                        int i14;
                        boolean z;
                        ad7 ad7Var;
                        TLRPC.Photo photo;
                        byte b5 = b;
                        zs8 zs8Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = zs8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                hm5Var = ((e) profileActivity2).parentLayout;
                                if (hm5Var != null) {
                                    hm5Var2 = ((e) profileActivity2).parentLayout;
                                    if (hm5Var2.getFragmentStack() != null) {
                                        for (int i15 = 0; i15 < hm5Var3.getFragmentStack().size(); i15++) {
                                            hm5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) hm5Var4.getFragmentStack().get(i15);
                                            if ((eVar instanceof ku1) && ((ku1) eVar).b() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new d41(r21.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, md6.J0(1, "TopicsDeleted")).j();
                                }
                                bfVar32.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = zs8Var.b;
                                i13 = ((e) profileActivity3).currentAccount;
                                if (rd7.w1(i13).B2()) {
                                    i14 = ((e) profileActivity3).currentAccount;
                                    kzg.b(i14);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = zs8Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                x8d x8dVar = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.E5 && F != null && x8dVar != null && (photo = x8dVar.fallback_photo) != null && photo.id == F.id) {
                                        x8dVar.fallback_photo = null;
                                        x8dVar.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().r2(x8dVar, true);
                                        profileActivity4.B4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.Q3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new v9d();
                                            qnc y = sc4.y(F2.sizes, 90, false, null, false);
                                            qnc y2 = sc4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new w9d();
                                        }
                                        profileActivity4.getMessagesController().k0(null);
                                    } else {
                                        h3c h3cVar = new h3c((byte) 0);
                                        h3cVar.id = F.id;
                                        h3cVar.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        h3cVar.file_reference = bArr;
                                        if (bArr == null) {
                                            h3cVar.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().k0(h3cVar);
                                        hg7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new ke7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    ja5 ja5Var = profileActivity4.r0;
                                    ArrayList arrayList2 = ja5Var.b1;
                                    ArrayList arrayList3 = ja5Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (ad7Var = ja5Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            ja5Var.Y0.remove(realPosition);
                                            ja5Var.X0.remove(realPosition);
                                            ja5Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            ja5Var.c1.remove(realPosition);
                                            ja5Var.d1.remove(realPosition);
                                            ja5Var.e1.remove(realPosition);
                                            ja5Var.h1.delete(realPosition);
                                            ja5Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                ja5Var.T0 = (vo5) arrayList2.get(0);
                                                ja5Var.U0 = null;
                                                ja5Var.V0 = null;
                                            }
                                            ja5Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            ad7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.r0.getRealCount() <= 0) {
                                        profileActivity4.r0.setVisibility(8);
                                        profileActivity4.i0.setForegroundAlpha(1.0f);
                                        profileActivity4.b0.setVisibility(0);
                                        profileActivity4.L0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), q33.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.D6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                    }
                                    profileActivity4.s2 = (pm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || pm.E1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    ja5 ja5Var2 = profileActivity4.r0;
                                    ja5Var2.L0 = true;
                                    ja5Var2.O0 = profileActivity4.O2;
                                    ja5Var2.u1 = null;
                                    ja5Var2.v1 = null;
                                    ja5Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    jq7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i16 = rd7.A5;
                                    notificationCenter.k(2, Integer.valueOf(rd7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder3.g(md6.M0(2131752532, null), null);
                profileActivity.showDialog(bfVar3);
                return;
            }
            if (i == 44) {
                i8 = ((e) profileActivity).currentAccount;
                yu0.l(i8, profileActivity.h1);
                return;
            }
            if (i == 21) {
                if (profileActivity.getParentActivity() != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || i21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                    ja5 ja5Var = profileActivity.r0;
                    vo5 D = ja5Var.D(ja5Var.getRealPosition());
                    if (D != null) {
                        boolean z = D.p == 2;
                        i7 = ((e) profileActivity).currentAccount;
                        sc4.I(i7);
                        File M = sc4.M(D.f, z ? "mp4" : null, true, true);
                        if (z && !M.exists()) {
                            M = new File(sc4.B(0), sc4.t("mp4", D.f));
                        }
                        if (M.exists()) {
                            MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new va(this, z, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 30) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 40) {
                d78 d78Var = new d78();
                d78Var.L = profileActivity;
                profileActivity.presentFragment(d78Var);
                return;
            }
            if (i == 42) {
                if (pm.g(profileActivity.getMessagesController().S2 + "/" + hif.p(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))))) {
                    d41.b0(profileActivity).k(false).j();
                    return;
                }
                return;
            }
            if (i == 43) {
                profileActivity.presentFragment(new sf1(null));
                return;
            }
            if (i == 31) {
                profileActivity.presentFragment(new sj6(null));
                return;
            }
            if (i != 33) {
                if (i == 34) {
                    i2 = ((e) profileActivity).currentAccount;
                    if (rd7.w1(i2).B2()) {
                        i5 = ((e) profileActivity).currentAccount;
                        kzg.b(i5);
                        return;
                    }
                    int realPosition = profileActivity.r0.getRealPosition();
                    vo5 D2 = profileActivity.r0.D(realPosition);
                    if (D2 != null) {
                        i3 = ((e) profileActivity).currentAccount;
                        sc4.I(i3);
                        Drawable[] drawableArr = PhotoViewer.m9;
                        File M2 = sc4.M(D2.f, PhotoViewer.p0(D2), true, true);
                        r9 = D2.p == 2;
                        if (r9) {
                            vo5 G = profileActivity.r0.G(realPosition);
                            i4 = ((e) profileActivity).currentAccount;
                            sc4.I(i4);
                            str = sc4.M(G == null ? null : G.f, PhotoViewer.p0(G), true, true).getAbsolutePath();
                        } else {
                            str = null;
                        }
                        profileActivity.u0.p(M2.getAbsolutePath(), str, r9);
                        return;
                    }
                    return;
                }
                if (i != 35) {
                    if (i == 36) {
                        profileActivity.u3();
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                ja5 ja5Var2 = profileActivity.r0;
                vo5 D3 = ja5Var2.D(ja5Var2.getRealPosition());
                if (D3 != null) {
                    byte b5 = D3.p;
                    bf bfVar4 = alertDialog$Builder4.a;
                    if (b5 == 2) {
                        r6 = 0;
                        bfVar4.V = md6.M0(2131754036, null);
                        bfVar4.X = md6.M0(2131754038, null);
                    } else {
                        r6 = 0;
                        bfVar4.V = md6.M0(2131754047, null);
                        bfVar4.X = md6.M0(2131754049, null);
                    }
                    final byte b6 = 2;
                    alertDialog$Builder4.j(md6.M0(2131751521, r6), new te(this) { // from class: ys8
                        public final /* synthetic */ zs8 b;

                        {
                            this.b = this;
                        }

                        /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                        @Override // te
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void r(bf bfVar32, int i12) {
                            hm5 hm5Var;
                            hm5 hm5Var2;
                            hm5 hm5Var3;
                            hm5 hm5Var4;
                            int i13;
                            int i14;
                            boolean z2;
                            ad7 ad7Var;
                            TLRPC.Photo photo;
                            byte b52 = b6;
                            zs8 zs8Var = this.b;
                            switch (b52) {
                                case 0:
                                    ArrayList arrayList = new ArrayList();
                                    ProfileActivity profileActivity2 = zs8Var.b;
                                    arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                    profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                    profileActivity2.M1 = (byte) 0;
                                    hm5Var = ((e) profileActivity2).parentLayout;
                                    if (hm5Var != null) {
                                        hm5Var2 = ((e) profileActivity2).parentLayout;
                                        if (hm5Var2.getFragmentStack() != null) {
                                            for (int i15 = 0; i15 < hm5Var3.getFragmentStack().size(); i15++) {
                                                hm5Var4 = ((e) profileActivity2).parentLayout;
                                                e eVar = (e) hm5Var4.getFragmentStack().get(i15);
                                                if ((eVar instanceof ku1) && ((ku1) eVar).b() == profileActivity2.j1) {
                                                    eVar.removeSelfFromStack();
                                                }
                                            }
                                        }
                                    }
                                    profileActivity2.finishFragment();
                                    Activity parentActivity2 = profileActivity2.getParentActivity();
                                    if (parentActivity2 != null) {
                                        new d41(r21.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, md6.J0(1, "TopicsDeleted")).j();
                                    }
                                    bfVar32.dismiss();
                                    break;
                                case 1:
                                    ProfileActivity profileActivity3 = zs8Var.b;
                                    i13 = ((e) profileActivity3).currentAccount;
                                    if (rd7.w1(i13).B2()) {
                                        i14 = ((e) profileActivity3).currentAccount;
                                        kzg.b(i14);
                                        break;
                                    } else {
                                        profileActivity3.m1 = true;
                                        profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                        break;
                                    }
                                default:
                                    ProfileActivity profileActivity4 = zs8Var.b;
                                    int realPosition2 = profileActivity4.r0.getRealPosition();
                                    TLRPC.Photo F = profileActivity4.r0.F(realPosition2);
                                    x8d x8dVar = profileActivity4.z2;
                                    if (profileActivity4.M2 == null || realPosition2 != 0) {
                                        if (profileActivity4.E5 && F != null && x8dVar != null && (photo = x8dVar.fallback_photo) != null && photo.id == F.id) {
                                            x8dVar.fallback_photo = null;
                                            x8dVar.flags &= -4194305;
                                            profileActivity4.getMessagesStorage().r2(x8dVar, true);
                                            profileActivity4.B4(false);
                                        }
                                        if (profileActivity4.r0.getRealCount() == 1) {
                                            profileActivity4.Q3(true);
                                        }
                                        if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                            TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                            if (F2 != null) {
                                                profileActivity4.getUserConfig().f().photo = new v9d();
                                                qnc y = sc4.y(F2.sizes, 90, false, null, false);
                                                qnc y2 = sc4.y(F2.sizes, 1000, false, null, false);
                                                if (y != null && y2 != null) {
                                                    profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                    profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                }
                                            } else {
                                                profileActivity4.getUserConfig().f().photo = new w9d();
                                            }
                                            profileActivity4.getMessagesController().k0(null);
                                        } else {
                                            h3c h3cVar = new h3c((byte) 0);
                                            h3cVar.id = F.id;
                                            h3cVar.access_hash = F.access_hash;
                                            byte[] bArr = F.file_reference;
                                            h3cVar.file_reference = bArr;
                                            if (bArr == null) {
                                                h3cVar.file_reference = new byte[0];
                                            }
                                            profileActivity4.getMessagesController().k0(h3cVar);
                                            hg7 messagesStorage = profileActivity4.getMessagesStorage();
                                            messagesStorage.a.b(new ke7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                        }
                                        ja5 ja5Var3 = profileActivity4.r0;
                                        ArrayList arrayList2 = ja5Var3.b1;
                                        ArrayList arrayList3 = ja5Var3.Z0;
                                        if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                            z2 = false;
                                        } else {
                                            TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                            if (photo2 == null || (ad7Var = ja5Var3.W0) == null) {
                                                arrayList3.remove(realPosition2);
                                                ja5Var3.Y0.remove(realPosition2);
                                                ja5Var3.X0.remove(realPosition2);
                                                ja5Var3.a1.remove(realPosition2);
                                                arrayList2.remove(realPosition2);
                                                ja5Var3.c1.remove(realPosition2);
                                                ja5Var3.d1.remove(realPosition2);
                                                ja5Var3.e1.remove(realPosition2);
                                                ja5Var3.h1.delete(realPosition2);
                                                ja5Var3.f1.remove(realPosition2);
                                                if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                    ja5Var3.T0 = (vo5) arrayList2.get(0);
                                                    ja5Var3.U0 = null;
                                                    ja5Var3.V0 = null;
                                                }
                                                ja5Var3.H0.g();
                                                z2 = arrayList3.isEmpty();
                                            } else {
                                                ad7Var.e(photo2.id);
                                                z2 = true;
                                            }
                                        }
                                        if (z2 || profileActivity4.r0.getRealCount() <= 0) {
                                            profileActivity4.r0.setVisibility(8);
                                            profileActivity4.i0.setForegroundAlpha(1.0f);
                                            profileActivity4.b0.setVisibility(0);
                                            profileActivity4.L0 = true;
                                            View m = profileActivity4.c.m(0);
                                            if (m != null) {
                                                profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), q33.h);
                                                break;
                                            }
                                        }
                                    } else {
                                        profileActivity4.u0.a();
                                        if (profileActivity4.D6 != 0) {
                                            profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                        }
                                        profileActivity4.s2 = (pm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || pm.E1()) ? false : true;
                                        profileActivity4.M2 = null;
                                        profileActivity4.N2 = null;
                                        ja5 ja5Var22 = profileActivity4.r0;
                                        ja5Var22.L0 = true;
                                        ja5Var22.O0 = profileActivity4.O2;
                                        ja5Var22.u1 = null;
                                        ja5Var22.v1 = null;
                                        ja5Var22.setCreateThumbFromParent(false);
                                        profileActivity4.B4(true);
                                        profileActivity4.Z3(false, true);
                                        jq7 notificationCenter = profileActivity4.getNotificationCenter();
                                        int i16 = rd7.A5;
                                        notificationCenter.k(2, Integer.valueOf(rd7.A5));
                                        profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                        profileActivity4.getUserConfig().u(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder4.g(md6.M0(2131752532, r6), r6);
                    profileActivity.showDialog(bfVar4);
                    TextView textView4 = (TextView) bfVar4.d(-1);
                    if (textView4 != null) {
                        fwe.X(textView4, eve.k7, profileActivity.D0);
                        return;
                    }
                    return;
                }
                return;
            }
            int realPosition2 = profileActivity.r0.getRealPosition();
            TLRPC.Photo F = profileActivity.r0.F(realPosition2);
            if (F != null) {
                ja5 ja5Var3 = profileActivity.r0;
                ArrayList arrayList = ja5Var3.f1;
                ArrayList arrayList2 = ja5Var3.e1;
                ArrayList arrayList3 = ja5Var3.d1;
                ArrayList arrayList4 = ja5Var3.c1;
                ArrayList arrayList5 = ja5Var3.a1;
                ArrayList arrayList6 = ja5Var3.Y0;
                ArrayList arrayList7 = ja5Var3.b1;
                ArrayList arrayList8 = ja5Var3.Z0;
                ad7 ad7Var = ja5Var3.W0;
                if (ad7Var != null) {
                    ad7Var.c(realPosition2);
                } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                    ja5Var3.g1++;
                    TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                    arrayList8.remove(realPosition2);
                    arrayList8.add(0, photo);
                    String str2 = (String) arrayList6.get(realPosition2);
                    arrayList6.remove(realPosition2);
                    arrayList6.add(0, str2);
                    ArrayList arrayList9 = ja5Var3.X0;
                    arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                    vo5 vo5Var = (vo5) arrayList5.get(realPosition2);
                    arrayList5.remove(realPosition2);
                    arrayList5.add(0, vo5Var);
                    vo5 vo5Var2 = (vo5) arrayList7.get(realPosition2);
                    arrayList7.remove(realPosition2);
                    arrayList7.add(0, vo5Var2);
                    vo5 vo5Var3 = (vo5) arrayList4.get(realPosition2);
                    arrayList4.remove(realPosition2);
                    arrayList4.add(0, vo5Var3);
                    pkf pkfVar = (pkf) arrayList3.get(realPosition2);
                    arrayList3.remove(realPosition2);
                    arrayList3.add(0, pkfVar);
                    Integer num = (Integer) arrayList2.get(realPosition2);
                    arrayList2.remove(realPosition2);
                    arrayList2.add(0, num);
                    Float f = (Float) arrayList.get(realPosition2);
                    arrayList.remove(realPosition2);
                    arrayList.add(0, f);
                    ja5Var3.T0 = (vo5) arrayList7.get(0);
                }
                ile ileVar = new ile();
                h3c h3cVar = new h3c((byte) 0);
                ileVar.id = h3cVar;
                h3cVar.id = F.id;
                h3cVar.access_hash = F.access_hash;
                h3cVar.file_reference = F.file_reference;
                yhf userConfig = profileActivity.getUserConfig();
                profileActivity.getConnectionsManager().sendRequest(ileVar, new k58((Object) this, (Object) userConfig, (Object) F, (byte) 8));
                profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                w8d b24 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                qnc y = sc4.y(F.sizes, 800, false, null, false);
                if (b24 != null) {
                    qnc y2 = sc4.y(F.sizes, 90, false, null, false);
                    u9d u9dVar = b24.photo;
                    u9dVar.photo_id = F.id;
                    u9dVar.photo_small = y2.location;
                    u9dVar.photo_big = y.location;
                    userConfig.v(b24);
                    userConfig.u(true);
                    i6 = ((e) profileActivity).currentAccount;
                    jq7.f(i6).k(jq7.l0, new Object[0]);
                    profileActivity.B4(true);
                }
                ja5 ja5Var4 = profileActivity.r0;
                ja5Var4.H0.g();
                ja5Var4.L();
            }
        }
    }
}
