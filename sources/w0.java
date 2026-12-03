// default package

import android.graphics.RectF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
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
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, s87 s87Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = s87Var;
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
                ((pic) obj).a(Integer.valueOf(i2));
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
                j54 j54Var = (j54) obj;
                if (j54Var.n != null && i2 != j54Var.s) {
                    bec becVar = j54Var.r;
                    if (becVar != null) {
                        becVar.A = i2;
                    }
                    j54Var.b(i2, true);
                    j54Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((tb4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ((zb5) obj).h1.x(i2, true);
                break;
            case 9:
                zb5 zb5Var = (zb5) ((af5) obj).d;
                zb5Var.z0(i2);
                zb5Var.dismiss();
                break;
            case 10:
                en6 en6Var = (en6) obj;
                if (!en6Var.c.q() && !en6Var.c.I) {
                    int n0 = en6Var.n0(i2);
                    if (en6Var.c.getCurrentPosition() == n0) {
                        Object c0 = en6Var.c0();
                        if (c0 instanceof dn6) {
                            ((dn6) c0).v();
                            break;
                        }
                    } else {
                        en6Var.u0(n0, true);
                        en6Var.c.D(n0);
                        break;
                    }
                }
                break;
            case 11:
                ((cq6) obj).S.f1(i2 + 8);
                break;
            case 12:
                jgb jgbVar = (jgb) obj;
                boolean contains = jgbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = jgbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    jgbVar.e.remove(Integer.valueOf(i2));
                }
                ol.e0(jgbVar.b, new km7(jgbVar, r7));
                break;
            case 13:
                ((wq7) obj).W0(i2);
                break;
            case 14:
                vz7 vz7Var = (vz7) obj;
                if (vz7Var.e.getAdapter() instanceof l34) {
                    r44 r44Var = ((l34) vz7Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !r44Var.x1) {
                        if (i2 == 0 && r44Var.w1) {
                            r44Var.P(true, true, false);
                            break;
                        }
                    } else {
                        r44Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                vz7Var.e.x(i2, false);
                break;
            case 15:
                vc8 vc8Var = (vc8) obj;
                m8 m8Var = vc8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    vc8Var.L.d(true);
                }
                if (i2 == 0) {
                    qj.J(vc8Var.getParentActivity(), vc8Var.I.a(), new rc8(vc8Var, (byte) 4));
                    break;
                } else {
                    vc8Var.a0(vc8Var.b, vc8Var.c, true, 0);
                    vc8Var.finishFragment();
                    break;
                }
                break;
            case 16:
                je8 je8Var = (je8) obj;
                m8 m8Var2 = je8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    je8Var.n0.d(true);
                }
                if (i2 == 0) {
                    qj.J(je8Var.getParentActivity(), je8Var.V.a(), new ce8(je8Var, b2));
                    break;
                } else {
                    je8Var.j0(0, true);
                    break;
                }
                break;
            case 17:
                s87 s87Var = (s87) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    ol.d3(new tb7((Object) cda.B(i2), s87.B0(s87Var.k), s87Var.e1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 18:
                ((gt8) obj).b.x(i2, true);
                break;
            case 19:
                jqc jqcVar = (jqc) obj;
                if (jqcVar.V == null && view.getAlpha() != 0.0f) {
                    jqcVar.c(i2, true);
                    break;
                }
                break;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                byte b3 = 14;
                if (i2 == 0) {
                    pw8 pw8Var = profileActivity.O;
                    if (!pw8Var.F1) {
                        if (toa.t0(pw8Var.getClosestTab())) {
                            pw8 pw8Var2 = profileActivity.O;
                            profileActivity.O.U0(pw8Var2.s1(pw8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().j5()) {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            nhb D = nhb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new ow8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new cq8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (toa.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    pw8 pw8Var3 = profileActivity.O;
                    int s1 = pw8Var3.s1(pw8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    h71 h71Var = profileActivity.D5;
                    if (h71Var != null) {
                        h71Var.run();
                        profileActivity.D5 = null;
                    }
                    t31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<s87> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.E(false);
                    if (!arrayList2.isEmpty()) {
                        tb7 tb7Var = new tb7((Object) profileActivity, a, s1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        b41.b0(profileActivity).K(R.raw.chats_archived, ol.T2(of6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), of6.M0(2131743526, null), tb7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    h71 h71Var2 = profileActivity.D5;
                    if (h71Var2 != null) {
                        h71Var2.run();
                        profileActivity.D5 = null;
                    }
                    t31.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<s87> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        int i5 = 0;
                        for (int i6 = 0; i6 < actionModeSelected2.size(); i6++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i6).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i5++;
                            }
                        }
                        i = i5;
                    } else {
                        i = 0;
                    }
                    profileActivity.O.E(false);
                    if (z3) {
                        profileActivity.O.f1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                            zArr2[i7] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new h71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        ge7 ge7Var = new ge7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? b41.b0(profileActivity).L(R.raw.contact_check, of6.G(i, "StorySavedTitle", new Object[0]), of6.M0(2131744124, null), of6.M0(2131743526, null), ge7Var).j() : b41.b0(profileActivity).J(R.raw.chats_archived, of6.G(i, "StoryArchived", new Object[0]), of6.M0(2131743526, null), 5000, false, ge7Var).j()).w = new ms8(profileActivity, zArr3, b3);
                        break;
                    }
                }
                break;
            case 21:
                z49 z49Var = ((k49) obj).h;
                l95 l95Var = z49Var.d;
                ArrayList arrayList4 = z49Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    z49Var.w = true;
                    z49Var.h.a(i2, true);
                    int i8 = ((i49) arrayList4.get(i2)).d;
                    int K0 = l95Var.K0();
                    if ((l95Var.m(i8) != null || Math.abs(i8 - K0) <= z49Var.r * 9) && lka.c()) {
                        c49 c49Var = new c49(z49Var.getContext());
                        c49Var.a = ((i49) arrayList4.get(i2)).d;
                        l95Var.v0(c49Var);
                        break;
                    } else {
                        z49Var.c.G0();
                        d07 d07Var = z49Var.f;
                        d07Var.b = K0 < i8 ? (byte) 0 : (byte) 1;
                        d07Var.o(i8, 0, false, false);
                        break;
                    }
                }
                break;
            case 22:
                ej ejVar = (ej) obj;
                EditTextBoldCursor editTextBoldCursor = ejVar.i1;
                ol.u1(editTextBoldCursor);
                ejVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                ejVar.dismiss();
                break;
            case 23:
                ((gm9) obj).Q.f4(i2);
                break;
            case 24:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 25:
                wwa wwaVar = ((xwa) obj).a2;
                int i10 = wwa.w;
                wwaVar.a(i2);
                break;
            case 26:
                ((wwa) obj).a(i2);
                break;
            case 27:
                o7b o7bVar = (o7b) obj;
                o7bVar.i0.D(i2);
                o7bVar.p0(i2, true);
                break;
            case 28:
                jgc jgcVar = (jgc) obj;
                int i11 = jgcVar.b.i.q;
                if (i11 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    mi0.e().b(false);
                    jgcVar.updateAppUpdateViews(i2, true);
                    break;
                } else if (i11 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    mi0 e2 = mi0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        ds7.e().k(ds7.T4, new Object[0]);
                    }
                    jgcVar.updateAppUpdateViews(i2, true);
                    break;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        ol.t2(g, "Telegram.apk", "application/vnd.android.package-archive", jgcVar.d, null, false);
                        break;
                    }
                }
                break;
            default:
                k1d k1dVar = (k1d) obj;
                EditText editText = k1dVar.a;
                TextView[] textViewArr = k1dVar.O;
                TextView textView = textViewArr[i2];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i2].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    k1dVar.a();
                    k1dVar.a();
                    Runnable runnable = k1dVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
