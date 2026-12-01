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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, a87 a87Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = a87Var;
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
                ((shc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((vh2) view).c(z, true);
                break;
            case 3:
                ((ov1) obj).k8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                j22Var.g2.getActionBarMenuOnItemClick().b(i2);
                j22Var.h2.w(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                p44 p44Var = (p44) obj;
                if (p44Var.n != null && i2 != p44Var.s) {
                    fdc fdcVar = p44Var.r;
                    if (fdcVar != null) {
                        fdcVar.A = i2;
                    }
                    p44Var.b(i2, true);
                    p44Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ab4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ((gb5) obj).h1.x(i2, true);
                break;
            case 9:
                gb5 gb5Var = (gb5) ((he5) obj).d;
                gb5Var.z0(i2);
                gb5Var.dismiss();
                break;
            case 10:
                mm6 mm6Var = (mm6) obj;
                if (!mm6Var.c.q() && !mm6Var.c.I) {
                    int m0 = mm6Var.m0(i2);
                    if (mm6Var.c.getCurrentPosition() == m0) {
                        Object b0 = mm6Var.b0();
                        if (b0 instanceof lm6) {
                            ((lm6) b0).u();
                            break;
                        }
                    } else {
                        mm6Var.t0(m0, true);
                        mm6Var.c.E(m0);
                        break;
                    }
                }
                break;
            case 11:
                ((kp6) obj).S.f1(i2 + 8);
                break;
            case 12:
                qfb qfbVar = (qfb) obj;
                boolean contains = qfbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = qfbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    qfbVar.e.remove(Integer.valueOf(i2));
                }
                gl.e0(qfbVar.b, new vl7(qfbVar, r7));
                break;
            case 13:
                fz7 fz7Var = (fz7) obj;
                if (fz7Var.e.getAdapter() instanceof r24) {
                    x34 x34Var = ((r24) fz7Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !x34Var.x1) {
                        if (i2 == 0 && x34Var.w1) {
                            x34Var.P(true, true, false);
                            break;
                        }
                    } else {
                        x34Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                fz7Var.e.x(i2, false);
                break;
            case 14:
                fc8 fc8Var = (fc8) obj;
                m8 m8Var = fc8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    fc8Var.L.d(true);
                }
                if (i2 == 0) {
                    ij.J(fc8Var.getParentActivity(), fc8Var.I.a(), new bc8(fc8Var, (byte) 4));
                    break;
                } else {
                    fc8Var.Z(fc8Var.b, fc8Var.c, true, 0);
                    fc8Var.finishFragment();
                    break;
                }
                break;
            case 15:
                td8 td8Var = (td8) obj;
                m8 m8Var2 = td8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    td8Var.n0.d(true);
                }
                if (i2 == 0) {
                    ij.J(td8Var.getParentActivity(), td8Var.V.a(), new md8(td8Var, b2));
                    break;
                } else {
                    td8Var.i0(0, true);
                    break;
                }
                break;
            case 16:
                a87 a87Var = (a87) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    gl.d3(new bb7((Object) nca.B(i2), a87.B0(a87Var.k), a87Var.e1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 17:
                ((rs8) obj).b.x(i2, true);
                break;
            case 18:
                mpc mpcVar = (mpc) obj;
                if (mpcVar.V == null && view.getAlpha() != 0.0f) {
                    mpcVar.c(i2, true);
                    break;
                }
                break;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i2 == 0) {
                    yv8 yv8Var = profileActivity.O;
                    if (!yv8Var.F1) {
                        if (eoa.t0(yv8Var.getClosestTab())) {
                            yv8 yv8Var2 = profileActivity.O;
                            profileActivity.O.U0(yv8Var2.s1(yv8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().k5()) {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            ugb D = ugb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new xv8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new np8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (eoa.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    yv8 yv8Var3 = profileActivity.O;
                    int s1 = yv8Var3.s1(yv8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    v61 v61Var = profileActivity.D5;
                    if (v61Var != null) {
                        v61Var.run();
                        profileActivity.D5 = null;
                    }
                    h31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<a87> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        bb7 bb7Var = new bb7((Object) profileActivity, a, s1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        p31.b0(profileActivity).K(R.raw.chats_archived, gl.T2(ve6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ve6.M0(2131743532, null), bb7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    v61 v61Var2 = profileActivity.D5;
                    if (v61Var2 != null) {
                        v61Var2.run();
                        profileActivity.D5 = null;
                    }
                    h31.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<a87> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.O.E(false);
                    if (z3) {
                        profileActivity.O.f1(8);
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
                        profileActivity.D5 = new v61((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        od7 od7Var = new od7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? p31.b0(profileActivity).L(R.raw.contact_check, ve6.G(i, "StorySavedTitle", new Object[0]), ve6.M0(2131744130, null), ve6.M0(2131743532, null), od7Var).j() : p31.b0(profileActivity).J(R.raw.chats_archived, ve6.G(i, "StoryArchived", new Object[0]), ve6.M0(2131743532, null), 5000, false, od7Var).j()).w = new is8(profileActivity, zArr3, (byte) 13);
                        break;
                    }
                }
                break;
            case 20:
                h49 h49Var = ((t39) obj).h;
                s85 s85Var = h49Var.d;
                ArrayList arrayList4 = h49Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    h49Var.w = true;
                    h49Var.h.a(i2, true);
                    int i7 = ((r39) arrayList4.get(i2)).d;
                    int K0 = s85Var.K0();
                    if ((s85Var.m(i7) != null || Math.abs(i7 - K0) <= h49Var.r * 9) && vja.c()) {
                        l39 l39Var = new l39(h49Var.getContext());
                        l39Var.a = ((r39) arrayList4.get(i2)).d;
                        s85Var.v0(l39Var);
                        break;
                    } else {
                        h49Var.c.G0();
                        lz6 lz6Var = h49Var.f;
                        lz6Var.b = K0 < i7 ? (byte) 0 : (byte) 1;
                        lz6Var.n(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 21:
                wi wiVar = (wi) obj;
                EditTextBoldCursor editTextBoldCursor = wiVar.i1;
                gl.u1(editTextBoldCursor);
                wiVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                wiVar.dismiss();
                break;
            case 22:
                ((ql9) obj).Q.e4(i2);
                break;
            case 23:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 24:
                dwa dwaVar = ((ewa) obj).a2;
                int i9 = dwa.w;
                dwaVar.a(i2);
                break;
            case 25:
                ((dwa) obj).a(i2);
                break;
            case 26:
                v6b v6bVar = (v6b) obj;
                v6bVar.i0.E(i2);
                v6bVar.o0(i2, true);
                break;
            case 27:
                nfc nfcVar = (nfc) obj;
                int i10 = nfcVar.b.i.q;
                if (i10 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    zh0.e().b(false);
                    nfcVar.updateAppUpdateViews(i2, true);
                    break;
                } else if (i10 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    zh0 e2 = zh0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        nr7.e().k(nr7.T4, new Object[0]);
                    }
                    nfcVar.updateAppUpdateViews(i2, true);
                    break;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        gl.t2(g, "Telegram.apk", "application/vnd.android.package-archive", nfcVar.d, null, false);
                        break;
                    }
                }
                break;
            default:
                p0d p0dVar = (p0d) obj;
                EditText editText = p0dVar.a;
                TextView[] textViewArr = p0dVar.O;
                TextView textView = textViewArr[i2];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i2].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    p0dVar.a();
                    p0dVar.a();
                    Runnable runnable = p0dVar.r;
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
