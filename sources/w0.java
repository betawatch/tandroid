// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, e97 e97Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = e97Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((fkc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((ii2) view).c(z, true);
                break;
            case 3:
                ((bw1) obj).l8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                w22 w22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                w22Var.g2.getActionBarMenuOnItemClick().b(i2);
                w22Var.h2.v(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                k54 k54Var = (k54) obj;
                if (k54Var.n != null && i2 != k54Var.s) {
                    rfc rfcVar = k54Var.r;
                    if (rfcVar != null) {
                        rfcVar.A = i2;
                    }
                    k54Var.b(i2, true);
                    k54Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((tb4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                xc4 xc4Var = (xc4) obj;
                vc4 vc4Var = xc4Var.L;
                if (vc4Var != null && i2 < vc4Var.l.size()) {
                    ((rc4) xc4Var.L.l.get(i2)).getClass();
                    ((rc4) xc4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((jc5) obj).h1.x(i2, true);
                break;
            case 10:
                jc5 jc5Var = (jc5) ((jf5) obj).d;
                jc5Var.z0(i2);
                jc5Var.dismiss();
                break;
            case 11:
                qn6 qn6Var = (qn6) obj;
                if (!qn6Var.c.r() && !qn6Var.c.I) {
                    int n0 = qn6Var.n0(i2);
                    if (qn6Var.c.getCurrentPosition() == n0) {
                        Object c0 = qn6Var.c0();
                        if (c0 instanceof pn6) {
                            ((pn6) c0).v();
                            break;
                        }
                    } else {
                        qn6Var.u0(n0, true);
                        qn6Var.c.D(n0);
                        break;
                    }
                }
                break;
            case 12:
                ((pq6) obj).S.j1(i2 + 8);
                break;
            case 13:
                xhb xhbVar = (xhb) obj;
                boolean contains = xhbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = xhbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    xhbVar.e.remove(Integer.valueOf(i2));
                }
                pl.e0(xhbVar.b, new wm7(xhbVar, r7));
                break;
            case 14:
                ((lr7) obj).s1(i2);
                break;
            case 15:
                d18 d18Var = (d18) obj;
                if (d18Var.e.getAdapter() instanceof m34) {
                    s44 s44Var = ((m34) d18Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !s44Var.x1) {
                        if (i2 == 0 && s44Var.w1) {
                            s44Var.P(true, true, false);
                            break;
                        }
                    } else {
                        s44Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                d18Var.e.x(i2, false);
                break;
            case 16:
                ee8 ee8Var = (ee8) obj;
                n8 n8Var = ee8Var.L;
                if (n8Var != null && n8Var.isShowing()) {
                    ee8Var.L.d(true);
                }
                if (i2 == 0) {
                    rj.J(ee8Var.getParentActivity(), ee8Var.I.a(), new ae8(ee8Var, (byte) 4));
                    break;
                } else {
                    ee8Var.a0(ee8Var.b, ee8Var.c, true, 0);
                    ee8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                sf8 sf8Var = (sf8) obj;
                n8 n8Var2 = sf8Var.n0;
                if (n8Var2 != null && n8Var2.isShowing()) {
                    sf8Var.n0.d(true);
                }
                if (i2 == 0) {
                    rj.J(sf8Var.getParentActivity(), sf8Var.V.a(), new lf8(sf8Var, b2));
                    break;
                } else {
                    sf8Var.j0(0, true);
                    break;
                }
                break;
            case 18:
                e97 e97Var = (e97) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    pl.e3(new fc7((Object) kea.B(i2), e97.B0(e97Var.k), e97Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((qu8) obj).b.x(i2, true);
                break;
            case 20:
                yrc yrcVar = (yrc) obj;
                if (yrcVar.V == null && view.getAlpha() != 0.0f) {
                    yrcVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
                if (i2 == 0) {
                    wx8 wx8Var = profileActivity.O;
                    if (!wx8Var.F1) {
                        if (bqa.x0(wx8Var.getClosestTab())) {
                            wx8 wx8Var2 = profileActivity.O;
                            profileActivity.O.Y0(wx8Var2.x1(wx8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            bjb D = bjb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new vx8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new mr8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (bqa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    wx8 wx8Var3 = profileActivity.O;
                    int x1 = wx8Var3.x1(wx8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    i71 i71Var = profileActivity.D5;
                    if (i71Var != null) {
                        i71Var.run();
                        profileActivity.D5 = null;
                    }
                    u31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<e97> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.F(false);
                    if (!arrayList2.isEmpty()) {
                        fc7 fc7Var = new fc7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        c41.b0(profileActivity).K(R.raw.chats_archived, pl.U2(ag6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ag6.M0(2131743481, null), fc7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    i71 i71Var2 = profileActivity.D5;
                    if (i71Var2 != null) {
                        i71Var2.run();
                        profileActivity.D5 = null;
                    }
                    u31.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<e97> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i5).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.O.F(false);
                    if (z3) {
                        profileActivity.O.j1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new i71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        me7 me7Var = new me7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? c41.b0(profileActivity).L(R.raw.contact_check, ag6.G(i, "StorySavedTitle", new Object[0]), ag6.M0(2131744079, null), ag6.M0(2131743481, null), me7Var).j() : c41.b0(profileActivity).J(R.raw.chats_archived, ag6.G(i, "StoryArchived", new Object[0]), ag6.M0(2131743481, null), 5000, false, me7Var).j()).w = new ro8(profileActivity, zArr3, (byte) 24);
                        break;
                    }
                }
                break;
            case 22:
                j69 j69Var = ((v59) obj).h;
                v95 v95Var = j69Var.d;
                ArrayList arrayList4 = j69Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    j69Var.w = true;
                    j69Var.h.a(i2, true);
                    int i7 = ((t59) arrayList4.get(i2)).d;
                    int K0 = v95Var.K0();
                    if ((v95Var.m(i7) != null || Math.abs(i7 - K0) <= j69Var.r * 9) && tla.c()) {
                        n59 n59Var = new n59(j69Var.getContext());
                        n59Var.a = ((t59) arrayList4.get(i2)).d;
                        v95Var.v0(n59Var);
                        break;
                    } else {
                        j69Var.c.G0();
                        p07 p07Var = j69Var.f;
                        p07Var.b = K0 < i7 ? (byte) 0 : (byte) 1;
                        p07Var.n(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                fj fjVar = (fj) obj;
                EditTextBoldCursor editTextBoldCursor = fjVar.i1;
                pl.v1(editTextBoldCursor);
                fjVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                fjVar.dismiss();
                break;
            case 24:
                ((nn9) obj).Q.e4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                lya lyaVar = ((mya) obj).a2;
                int i9 = lya.w;
                lyaVar.a(i2);
                break;
            case 27:
                ((lya) obj).a(i2);
                break;
            default:
                c9b c9bVar = (c9b) obj;
                c9bVar.i0.D(i2);
                c9bVar.p0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
